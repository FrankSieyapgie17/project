package com.licence.project.controller.Api;

import com.licence.project.dto.MarqueDto;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;

@Api(APP_ROOT + "/marque"  )
@RequestMapping(path = "marque")
public interface MarqueApi {

    @GetMapping(path = "/findByNomMarque", produces = MediaType.APPLICATION_JSON_VALUE)
    MarqueDto findByNomMarque(@RequestParam("nom") String nom);

    @GetMapping(path = "/findByIdMarque/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    MarqueDto findByIdMarque(@PathVariable Long id);

    @GetMapping(path = "/listeMarque", produces = MediaType.APPLICATION_JSON_VALUE)
    List<MarqueDto> findAllMarque();

    @DeleteMapping(path = "/deleteMarque")
    String deleteMarque(@RequestParam("id") Long id);

    @PutMapping(path = "/updateMarque", consumes = MediaType.APPLICATION_JSON_VALUE)
    String updateMarque(@RequestBody MarqueDto marqueDto);

    @PostMapping(path = "/createMarque", produces = MediaType.APPLICATION_JSON_VALUE)
    String addMarque(@RequestBody MarqueDto marqueDto);


}
