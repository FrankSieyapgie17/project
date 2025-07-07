package com.licence.project.controller.Api;

import com.licence.project.dto.ChandePasswordDto;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.UtilisateurRoleDto;
import io.swagger.annotations.Api;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;

@Api(APP_ROOT + "/utilisateur")
@Tag(name = "Utilisateur API", description = "API de gestion des utilisateurs")
public interface UtilisateurApi {

    @Operation(summary = "Récupère la liste des utilisateurs", operationId = "getAllUsers")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des utilisateurs récupérée avec succès"),
            @ApiResponse(responseCode = "403", description = "Accès non autorisé")
    })
    @GetMapping(path = APP_ROOT + "/listeUtilisateur")
    ResponseEntity<List<UtilisateurDto>> utilisateurList();

    @Operation(summary = "Récupère un utilisateur par son ID", operationId = "getUserById")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Utilisateur trouvé"),
            @ApiResponse(responseCode = "404", description = "Utilisateur non trouvé")
    })
    @GetMapping(path = APP_ROOT + "/utilisateur/getIdUtilisateur/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto findByIdUser(
            @Parameter(description = "ID de l'utilisateur", required = true)
            @PathVariable Long id);

    @Operation(summary = "Met à jour un utilisateur", operationId = "updateUser")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Utilisateur mis à jour"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PatchMapping(path = APP_ROOT + "/utilisateur/updateUtilisateur")
    String updateUser(
            @Parameter(description = "Données de l'utilisateur", required = true)
            @RequestBody UtilisateurDto utilisateurDto);

    @Operation(summary = "Supprime un utilisateur", operationId = "deleteUser")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Utilisateur supprimé"),
            @ApiResponse(responseCode = "404", description = "Utilisateur non trouvé")
    })
    @DeleteMapping(path = APP_ROOT + "/utilisateur/deleteUtilisateur/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<Void> deleteUser(
            @Parameter(description = "ID de l'utilisateur à supprimer", required = true)
            @PathVariable Long id);

    @Operation(summary = "Crée un nouvel utilisateur", operationId = "createUser")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Utilisateur créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping(path = APP_ROOT + "/utilisateur/createUtilisateur", produces = MediaType.APPLICATION_JSON_VALUE)
    //@PreAuthorize("hasRole('ROLE_ADMIN')")
    UtilisateurDto creerUser(
            @Parameter(description = "Données du nouvel utilisateur", required = true)
            @RequestBody UtilisateurDto utilisateurDto);

    @Operation(summary = "Trouve un utilisateur par son nom", operationId = "getUserByName")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Utilisateur trouvé"),
            @ApiResponse(responseCode = "404", description = "Utilisateur non trouvé")
    })
    @GetMapping(path = APP_ROOT + "/utilisateur/getNameUtilisateur/{name}", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto findByNomUser(
            @Parameter(description = "Nom de l'utilisateur", required = true)
            @PathVariable String name);

    @Operation(summary = "Trouve un utilisateur par son email", operationId = "getUserByEmail")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Utilisateur trouvé"),
            @ApiResponse(responseCode = "404", description = "Utilisateur non trouvé")
    })
    @GetMapping(path = APP_ROOT + "/utilisateur/getEmailUtilisateur/{email}", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto findByEmailUser(
            @Parameter(description = "Email de l'utilisateur", required = true)
            @PathVariable String email);

    @Operation(summary = "Ajoute un rôle à un utilisateur", operationId = "addRoleToUser")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Rôle ajouté"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")
    })
    @PostMapping(path = APP_ROOT + "/utilisateur/addRolesUser", produces = MediaType.APPLICATION_JSON_VALUE)
   // @PreAuthorize("hasRole('ADMIN')")
    String ajoutRoleUtilisateur(
            @Parameter(description = "Association utilisateur-rôle", required = true)
            @RequestBody UtilisateurRoleDto utilisateurRoleDto);

    @Operation(summary = "Supprime un rôle d'un utilisateur", operationId = "removeRoleFromUser")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Rôle supprimé"),
            @ApiResponse(responseCode = "404", description = "Association non trouvée")
    })
    @DeleteMapping(path = APP_ROOT + "/deleteRoleToUser/{idUser}/{idRole}", produces = MediaType.APPLICATION_JSON_VALUE)
   // @PreAuthorize("hasRole('ADMIN')")
    String deleteRolesUser(
            @Parameter(description = "ID de l'utilisateur", required = true)
            @PathVariable Long idUser,
            @Parameter(description = "ID du rôle", required = true)
            @PathVariable Long idRole);

    @Operation(summary = "Modifie le mot de passe", operationId = "changePassword")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Mot de passe modifié"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")
    })
    @PostMapping(path = APP_ROOT + "/utilisateur/changePasswordUtilisateur", produces = MediaType.APPLICATION_JSON_VALUE)
    String modifierModDePasse(
            @Parameter(description = "Données de changement de mot de passe", required = true)
            @RequestBody ChandePasswordDto chandePasswordDto);

    @Operation(summary = "Réinitialise le mot de passe", operationId = "resetPassword")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Mot de passe réinitialisé"),
            @ApiResponse(responseCode = "404", description = "Utilisateur non trouvé")
    })
    @GetMapping(path = APP_ROOT + "/utilisateur/resetPasswordUtilisateur/{login}", produces = MediaType.APPLICATION_JSON_VALUE)
    String resetPassword(
            @Parameter(description = "Login de l'utilisateur", required = true)
            @PathVariable String login);

    @Operation(summary = "Trouve un utilisateur par son login", operationId = "getUserByLogin")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Utilisateur trouvé"),
            @ApiResponse(responseCode = "404", description = "Utilisateur non trouvé")
    })
    @GetMapping(path = APP_ROOT + "/utilisateur/findByLoginUtilisateur/{login}", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto findByLogin(
            @Parameter(description = "Login de l'utilisateur", required = true)
            @PathVariable String login);

    @Operation(summary = "Récupère l'utilisateur courant", operationId = "getCurrentUser")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Utilisateur courant"),
            @ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping(path = APP_ROOT + "/utilisateur/getCurrentUser", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto getCurrentUser();

    @Operation(summary = "Liste les rôles d'un utilisateur", operationId = "getUserRoles")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des rôles"),
            @ApiResponse(responseCode = "404", description = "Utilisateur non trouvé")
    })
    @GetMapping(path = APP_ROOT + "/listRoleToUser/{idUser}", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurRoleDto listRoleToUser(
            @Parameter(description = "ID de l'utilisateur", required = true)
            @PathVariable Long idUser);
}