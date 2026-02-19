package br.com.security.mapper.send;

import br.com.security.dto.send.TaskSendDTO;
import br.com.security.mapper.GenericMapper;
import br.com.security.model.Task;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskSendMapper extends GenericMapper<Task, TaskSendDTO> {
}
