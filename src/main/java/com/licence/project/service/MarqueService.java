package com.licence.project.service;

import com.licence.project.Criteria.MarqueCriteria;
import com.licence.project.dto.MarqueDto;

import java.util.List;

public interface MarqueService {

    MarqueDto findByNom(String nom);
    MarqueDto findById(Long id);
    List<MarqueDto> findAll();
    String delete(Long id);
    String update(MarqueDto marqueDto);
    String add(MarqueDto marqueDto);
    List<MarqueDto> findByCriteria(MarqueCriteria criteria);
}
