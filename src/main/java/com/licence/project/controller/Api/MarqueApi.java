package com.licence.project.controller.Api;

import com.licence.project.Criteria.MarqueCriteria;
import com.licence.project.dto.MarqueDto;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;

@Api(APP_ROOT + "/marque"  )
public interface MarqueApi {

    @GetMapping(path = APP_ROOT + "/marque/findByNomMarque", produces = MediaType.APPLICATION_JSON_VALUE)
    MarqueDto findByNomMarque(@RequestParam("nom") String nom);

    @GetMapping(path = APP_ROOT + "/marque/findByIdMarque/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    MarqueDto findByIdMarque(@PathVariable Long id);

    @GetMapping(path = APP_ROOT + "/marque/listeMarque", produces = MediaType.APPLICATION_JSON_VALUE)
    List<MarqueDto> findAllMarque();

    @DeleteMapping(path = APP_ROOT + "/marque/deleteMarque")
    String deleteMarque(@RequestParam("id") Long id);

    @PutMapping(path = APP_ROOT + "/marque/updateMarque", consumes = MediaType.APPLICATION_JSON_VALUE)
    String updateMarque(@RequestBody MarqueDto marqueDto);

    @PostMapping(path = APP_ROOT + "/marque/createMarque", produces = MediaType.APPLICATION_JSON_VALUE)
    String addMarque(@RequestBody MarqueDto marqueDto);

    @PostMapping(path = APP_ROOT + "/marque/findByCriteria", produces = MediaType.APPLICATION_JSON_VALUE)
    List<MarqueDto> findAllByCriteria(@RequestBody MarqueCriteria marqueCriteria);

}
