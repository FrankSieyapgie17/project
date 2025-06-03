package com.licence.project.controller.Api;

import com.licence.project.dto.ReceptionDto;
import com.licence.project.models.Reception;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/reception")
@RequestMapping(path = "receptions")
public interface ReceptionApi {
    @GetMapping(path = "liste", produces = MediaType.APPLICATION_JSON_VALUE)
    List<ReceptionDto> receptionList();

    @DeleteMapping(path = "delete/{id}")
    void deleteCmd(@PathVariable Long id);

    @PostMapping(path = "create", consumes = MediaType.APPLICATION_JSON_VALUE)
    ReceptionDto creer(@RequestBody ReceptionDto receptionDto);


    @GetMapping(path = "get/{id}")
    ReceptionDto obtenirId(@PathVariable Long id);
}
