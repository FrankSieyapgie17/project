package com.licence.project.RH.service.impl;


import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Exception.InvalidOperationException;
import com.licence.project.RH.dto.ContratDto;
import com.licence.project.RH.dto.EmployeDto;
import com.licence.project.RH.enumeration.StatutContrat;
import com.licence.project.RH.enumeration.StatutEmploye;
import com.licence.project.RH.enumeration.TypeContrat;
import com.licence.project.RH.mapper.ContratMapper;
import com.licence.project.RH.mapper.EmployeMapper;
import com.licence.project.RH.models.Contrat;
import com.licence.project.RH.models.Employe;
import com.licence.project.RH.repository.ContactRepository;
import com.licence.project.RH.repository.EmployeRepository;
import com.licence.project.RH.service.EmailService;
import com.licence.project.RH.service.RessourceHumaineService;
import com.licence.project.dto.RolesDto;
import com.licence.project.mapper.RolesMapper;
import com.licence.project.models.Utilisateur;
import com.licence.project.service.RolesServcie;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RessourceHumaineServiceImpl implements RessourceHumaineService {
    private final EmployeRepository employeRepository;
    private final ContactRepository contactRepository;
    private final EmployeMapper employeMapper;
    private final EmailService emailService;
    private final ContratMapper contratMapper;
    private final RolesMapper rolesMapper;
    private final RolesServcie rolesServcie;

    @Override
    public EmployeDto createEmploye(EmployeDto dto) {

        RolesDto role = rolesServcie.findById(dto.getRoleId());

        Employe employe = new Employe();
        employe.setNom(dto.getNom());
        employe.setPrenom(dto.getPrenom());
        employe.setEmail(dto.getEmail());
        employe.setTelephone(dto.getTelephone());
        employe.setNumeroMatricule(generateMatricule());
        employe.setStatut(StatutEmploye.INACTIF);
        employe.setRole(rolesMapper.toEntity(role));

        if (userAlreadyExist(dto.getEmail())) {
            throw new InvalidOperationException("Cet email exite déjà dans la BD", ErrorCodes.UTILISATEUR_ALREADY_EXITS);
        }
        return employeMapper.toDto(employeRepository.save(employe));
    }

    @Override
    public void activateEmployeeWithContract(Long employeId, BigDecimal salaire,
                                             Integer dureeMois, String poste,
                                             TypeContrat typeContrat, String message) {

        Employe employe = employeRepository.findById(employeId)
                .orElseThrow(() -> new EntityNotFoundException("Employé non trouvé dans notre système"));

        // Créer le contrat
        Contrat contrat = new Contrat();
        contrat.setNumeroContrat(generateContractNumber());
        contrat.setSalaire(salaire);
        contrat.setDateDebut(LocalDate.now());
        contrat.setDateFin(LocalDate.now().plusMonths(dureeMois));
        contrat.setDureeMois(dureeMois);
        contrat.setTypeContrat(typeContrat);
        contrat.setStatutContrat(StatutContrat.ACTIF);
        contrat.setEmploye(employe);

        contactRepository.save(contrat);

        // Activer l'employé
        employe.setStatut(StatutEmploye.ACTIF);
        employeRepository.save(employe);

        // Envoyer l'email d'activation
        EmployeDto activationDto = EmployeDto.builder()
                .nom(employe.getNom())
                .prenom(employe.getPrenom())
                .email(employe.getEmail())
                .role(rolesMapper.toDto(employe.getRole()))
                .build();

        emailService.sendEmployeeActivationEmail(activationDto);
    }

    @Override
    public Contrat renewContract(Long contratId, BigDecimal nouveauSalaire,
                                 Integer nouvelleDuree, String message) {

        Contrat ancienContrat = contactRepository.findById(contratId)
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé"));

        // Marquer l'ancien contrat comme renouvelé
        ancienContrat.setStatutContrat(StatutContrat.RENOUVELE);
        contactRepository.save(ancienContrat);

        // Créer le nouveau contrat
        Contrat nouveauContrat = new Contrat();
        nouveauContrat.setNumeroContrat(generateContractNumber());
        nouveauContrat.setSalaire(nouveauSalaire);
        nouveauContrat.setDateDebut(ancienContrat.getDateFin().plusDays(1));
        nouveauContrat.setDateFin(nouveauContrat.getDateDebut().plusMonths(nouvelleDuree));
        nouveauContrat.setDureeMois(nouvelleDuree);
        nouveauContrat.setTypeContrat(ancienContrat.getTypeContrat());
        nouveauContrat.setStatutContrat(StatutContrat.ACTIF);
        nouveauContrat.setEmploye(ancienContrat.getEmploye());
        nouveauContrat.setRenouvelleDepuisContratId(contratId);

        contactRepository.save(nouveauContrat);

        // Envoyer email de renouvellement
        EmployeDto activationDto = EmployeDto.builder()
                .nom(ancienContrat.getEmploye().getNom())
                .prenom(ancienContrat.getEmploye().getPrenom())
                .email(ancienContrat.getEmploye().getEmail())
                .build();

        emailService.sendEmployeeActivationEmail(activationDto);

        return nouveauContrat;
    }

    @Override
    public List<Contrat> getExpiringContracts(int daysAhead) {
        LocalDate dateLimit = LocalDate.now().plusDays(daysAhead);
        return contactRepository.findExpiringContracts(dateLimit);
    }

    @Override
    public void deactivateEmployee(Long employeId, String reason) {
        Employe employe = employeRepository.findById(employeId)
                .orElseThrow(() -> new RuntimeException("Employé non trouvé"));

        employe.setStatut(StatutEmploye.INACTIF);
        employeRepository.save(employe);

        // Mettre fin aux contrats actifs
        Optional<Contrat> contratActif = contactRepository.findActiveContractByEmployeId(employeId);
        if (contratActif.isPresent()) {
            Contrat contrat = contratActif.get();
            contrat.setStatutContrat(StatutContrat.RESILIE);
            contrat.setDescription(reason);
            contactRepository.save(contrat);
        }
    }

    private String generateMatricule() {
        return "EMP" + System.currentTimeMillis();
    }

    private String generateContractNumber() {
        return "CNT" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    @Override
    public List<EmployeDto> getAllActiveEmployees() {
        return employeRepository.findByStatut(StatutEmploye.ACTIF)
                .stream().map(employeMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<ContratDto> getEmployeeContracts(Long employeId) {
        return contactRepository.findByEmployeId(employeId).stream()
                .map(contratMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public ContratDto getActiveContract(Long employeId) {
        if(employeId == null) {
            throw new InvalidOperationException("Aucun employé n'existe avec un id null dans notre système");
        }
        return contactRepository.findActiveContractByEmployeId(employeId).map(contratMapper::toDto)
                .orElseThrow(()-> new EntityNotFoundException("cet employé est invalid dans notre sysème"));
    }

    @Override
    public String deleteEmploye(Long employeId) {
        if(employeId==null) {
            throw new InvalidOperationException("Impossible de supprimer un employé avec l'ID null");
        }
        employeRepository.deleteById(employeId);
        return "Employé supprimer avec succès";
    }

    @Override
    public String UpdateEmploye(EmployeDto employeDto) {
        if(employeDto.getId() != null) {
            employeMapper.toDto(employeRepository.save(employeMapper.toEntity(employeDto)));
        }
        return "Les information de cet employé ont été mis à jour avec succès";
    }

    @Override
    public List<EmployeDto> getAllEmploye() {
        return employeRepository.findAll().stream().map(employeMapper::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public List<ContratDto> getAllContrat() {
        return contactRepository.findAll().stream().map(contratMapper::toDto).collect(Collectors.toList());
    }

    private boolean userAlreadyExist(String email) {
        Optional<Employe> employe = employeRepository.findByEmail(email);
        return employe.isPresent();
    }
}
