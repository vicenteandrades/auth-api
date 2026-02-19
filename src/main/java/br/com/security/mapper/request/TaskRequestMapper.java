package br.com.security.mapper.request;

import br.com.security.dto.request.TaskRequestDTO;
import br.com.security.mapper.GenericMapper;
import br.com.security.model.Task;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskRequestMapper extends GenericMapper<Task, TaskRequestDTO> {
}
