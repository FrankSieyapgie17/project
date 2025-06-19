package com.licence.project.repository;

import com.licence.project.models.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RolesRepository extends JpaRepository<Roles, Long> {

    @Query("select r from Roles r join r.utilisateurs u where u.id =: id")
    List<Roles> findAllRolesOfUser(@Param("id") Long id );
}
