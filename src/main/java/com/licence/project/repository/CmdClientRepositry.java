package com.licence.project.repository;

import com.licence.project.models.CmdClient;
import com.licence.project.models.enumeration.StatusCmd;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CmdClientRepositry extends JpaRepository<CmdClient, Long> {
    Optional<CmdClient> findByStatusCmd(StatusCmd statusCmd);

    @Query("select c from CmdClient c JOIN c.produits p where p.id = : idProd ")
    List<CmdClient> findAllByProduitsId(@Param("idProd") Long idProd);
}
