package com.licence.project.controller.Api;

import com.licence.project.dto.CategorieDto;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/categorie")
@RequestMapping
public interface CategorieApi {


    @GetMapping(path = "liste", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<CategorieDto> findAll();

    @PostMapping(path = "create", consumes = MediaType.APPLICATION_JSON_VALUE)
    public CategorieDto create(@RequestBody CategorieDto categorieDto);

    @PutMapping(path = "update", consumes = MediaType.APPLICATION_JSON_VALUE )
    public String updateCategorie(@RequestBody CategorieDto categorieDto);

    @GetMapping(path = "name", produces = MediaType.APPLICATION_JSON_VALUE)
    public CategorieDto findByNom(String nom);

    @GetMapping(path = "del/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public CategorieDto findById(@PathVariable Long id);

    @DeleteMapping(path = "delete/{id}")
    public void delete(@PathVariable Long id);


}
