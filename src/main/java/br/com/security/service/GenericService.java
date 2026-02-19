package br.com.security.service;

import br.com.security.exception.ResponseNotFoundException;
import br.com.security.mapper.GenericMapper;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GenericService <T,REQUESTDTO, SENDDTO,ID>{
    JpaRepository<T,ID> repository();
    GenericMapper<T,REQUESTDTO> requestMapper();
    GenericMapper<T,SENDDTO> sendMapper();

    default List<SENDDTO> get(){
        List<T> list = repository().findAll();
        return sendMapper().loListDto(list);
    }

    default SENDDTO findById(ID id){
        T entity = repository().findById(id)
                .orElseThrow(() -> new ResponseNotFoundException("Entidade não encontrada"));
        return sendMapper().toDTO(entity);
    }

    default REQUESTDTO post(REQUESTDTO dto){
        T entity = requestMapper().toEntity(dto);
        repository().save(entity);
        return dto;
    }

    default void delete(ID id){
        T entity = repository().findById(id)
                .orElseThrow(() -> new ResponseNotFoundException("Entidade não encontrada"));

        repository().delete(entity);
    }

}
