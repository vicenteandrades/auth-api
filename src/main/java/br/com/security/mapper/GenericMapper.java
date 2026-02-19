package br.com.security.mapper;

import java.util.List;

public interface GenericMapper <T, DTO>{
    DTO toDTO(T entity);
    List<DTO> loListDto(List<T> list);
    T toEntity(DTO dto);
}