package com.licence.project.controller.Api;

import com.licence.project.dto.CategorieDto;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/categorie")
@RequestMapping(APP_ROOT + "/categorie")
public interface CategorieApi {


    @GetMapping(path = "/liste", produces = MediaType.APPLICATION_JSON_VALUE)
    List<CategorieDto> findAll();

    @PostMapping(path = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYE', 'SECRETAIRE')")
    CategorieDto create(@RequestBody CategorieDto categorieDto);

    @PreAuthorize("hasAnyRole('ADMIN', 'SECRETAIRE')")
    @PutMapping(path = "/update", consumes = MediaType.APPLICATION_JSON_VALUE)
    String updateCategorie(@RequestBody CategorieDto categorieDto);

    @GetMapping(path = "/name", produces = MediaType.APPLICATION_JSON_VALUE)
    CategorieDto findByNom(String nom);

    @GetMapping(path = "/del/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    CategorieDto findById(@PathVariable Long id);

    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYE', 'SECRETAIRE')")
    @DeleteMapping(path = "/delete/{id}")
    void delete(@PathVariable Long id);
}
