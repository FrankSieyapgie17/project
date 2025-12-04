package com.licence.project.controller.Api;

import com.licence.project.dto.CategorieDto;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/categorie")
public interface CategorieApi {


    @GetMapping(path =APP_ROOT + "/categorie/listeCategorie", produces = MediaType.APPLICATION_JSON_VALUE)
    List<CategorieDto> findAllCategorie();

    @PostMapping(path = APP_ROOT + "/categorie/createCategorie", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
   // @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_SECRETAIRE')")
    CategorieDto createCategorie(@RequestBody CategorieDto categorieDto);

    //@PreAuthorize("hasAnyRole('ADMIN', 'SECRETAIRE')")
    @PutMapping(path = APP_ROOT + "/categorie/updateCategorie", consumes = MediaType.APPLICATION_JSON_VALUE)
    String updateCategorie(@RequestBody CategorieDto categorieDto);

    @GetMapping(path = APP_ROOT + "/categorie/nameCategorie", produces = MediaType.APPLICATION_JSON_VALUE)
    List<CategorieDto> findByNomClientCategorie(String nom);

    @GetMapping(path = APP_ROOT + "/categorie/getIdCategorie/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    CategorieDto findByIdCategorie(@PathVariable Long id);

    //@PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping(path = APP_ROOT + "/categorie/deleteCategorie/{id}")
    void deleteCategorie(@PathVariable Long id);

    @GetMapping(path = APP_ROOT + "/categorie/getByAgent")
    List<CategorieDto> findByAgent(@RequestParam String agent);
}
