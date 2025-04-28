package com.licence.project.controller.Api;

import com.licence.project.dto.ReceptionDto;
import com.licence.project.models.Reception;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(path = "reception")
public interface ReceptionApi {
    @GetMapping(path = "liste", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ReceptionDto> receptionList();
    @DeleteMapping(path = "delete/{id}")
    public void deleteCmd(@PathVariable Long id);
    @PostMapping(path = "create", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ReceptionDto creer(@RequestBody ReceptionDto receptionDto);
    @PutMapping(path = "update")
    public String modidifierCmd(@RequestBody ReceptionDto receptionDto);

    @GetMapping(path = "get/{id}")
    public ReceptionDto obtenirId(@PathVariable Long id);
}
