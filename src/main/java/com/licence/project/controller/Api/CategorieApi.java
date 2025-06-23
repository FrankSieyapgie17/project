package com.licence.project.controller.Api;

import com.licence.project.dto.CategorieDto;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/categorie")
@RequestMapping("categorie")
public interface CategorieApi {


    @GetMapping(path = "/listeCategorie", produces = MediaType.APPLICATION_JSON_VALUE)
    List<CategorieDto> findAllCategorie();

    @PostMapping(path = "/createCategorie", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    //@PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYE', 'SECRETAIRE')")
    CategorieDto createCategorie(@RequestBody CategorieDto categorieDto);

    //@PreAuthorize("hasAnyRole('ADMIN', 'SECRETAIRE')")
    @PutMapping(path = "/updateCategorie", consumes = MediaType.APPLICATION_JSON_VALUE)
    String updateCategorie(@RequestBody CategorieDto categorieDto);

    @GetMapping(path = "/nameCategorie", produces = MediaType.APPLICATION_JSON_VALUE)
    CategorieDto findByNomClientCategorie(String nom);

    @GetMapping(path = "/getIdCategorie/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    CategorieDto findByIdCategorie(@PathVariable Long id);

    //@PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYE', 'SECRETAIRE')")
    @DeleteMapping(path = "/deleteCategorie/{id}")
    void deleteCategorie(@PathVariable Long id);
}
