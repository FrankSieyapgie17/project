package com.licence.project.mapper;

import org.mapstruct.Mapper;

import java.util.List;

public interface EntityMapper<D, E> {
    D toDto(E entity);
    E toEntity(D dto);
    List<D> toDto(List<E> dtoList);
    List<E> toEntity(List<D> entityList);
}
