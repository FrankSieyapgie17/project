package com.licence.project.repository;

import com.licence.project.models.CmdClient;
import com.licence.project.models.StatusCmd;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CmdClientRepositry extends JpaRepository<CmdClient, Long> {
    Optional<CmdClient> findByStatusCmd(StatusCmd statusCmd);

    List<CmdClient> findAllByProduitsId(Long idProd);
}
