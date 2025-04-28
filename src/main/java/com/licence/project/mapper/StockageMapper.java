package com.licence.project.mapper;

import com.licence.project.dto.StockageDto;
import com.licence.project.models.Stockage;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StockageMapper extends EntityMapper<StockageDto, Stockage> {
}
