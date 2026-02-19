package br.com.security.service;

import br.com.security.dto.request.TaskRequestDTO;
import br.com.security.dto.request.TaskUpdateDTO;
import br.com.security.dto.send.TaskSendDTO;
import br.com.security.exception.ResponseNotFoundException;
import br.com.security.mapper.GenericMapper;
import br.com.security.mapper.request.TaskRequestMapper;
import br.com.security.mapper.send.TaskSendMapper;
import br.com.security.model.Task;
import br.com.security.repository.TaskRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class TaskService implements GenericService<Task, TaskRequestDTO, TaskSendDTO, Long>{

    private final TaskRepository repository;
    private final TaskRequestMapper requestMapper;

    public TaskService(TaskRepository repository, TaskRequestMapper requestMapper, TaskSendMapper sendMapper) {
        this.repository = repository;
        this.requestMapper = requestMapper;
        this.sendMapper = sendMapper;
    }

    private final TaskSendMapper sendMapper;

    @Override
    public JpaRepository<Task, Long> repository() {
        return this.repository;
    }

    @Override
    public GenericMapper<Task, TaskRequestDTO> requestMapper() {
        return this.requestMapper;
    }

    @Override
    public GenericMapper<Task, TaskSendDTO> sendMapper() {
        return this.sendMapper;
    }

    public TaskSendDTO update(Long id, TaskUpdateDTO dto){
        Task task = repository.findById(id)
                .orElseThrow(() -> new ResponseNotFoundException("Tarefa não encontrada"));

        task.setTitle(dto.title());
        task.setDescription(dto.description());
        task.setPriority(dto.priority());
        task.setStatus(dto.status());

        repository.save(task);

        return sendMapper.toDTO(task);
    }
}
