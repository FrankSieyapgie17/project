package com.licence.project.repository;

import com.licence.project.models.auth.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Long> {
    @Query(value = """
        select t from Token t inner join Utilisateur u\s
        on t.user.id = u.id\s
        where u.id = :id and (t.expired = false or t.revoked = false)\s
        """)
    List<Token> findAllValidTokenByUser(@Param("id") final Long id); //La fonction de cette méthode est d'interroger la base de données pour obtenir une liste de jetons valides pour l'utilisateur, c'est-à-dire des jetons qui n'ont pas expiré et qui n'ont pas été révoqués, en fonction du paramètre d'identification de l'utilisateur transmis.

    Optional<Token> findByValue(final String token);

}
