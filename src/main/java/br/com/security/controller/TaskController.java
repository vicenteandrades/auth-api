package br.com.security.controller;

import br.com.security.dto.request.TaskRequestDTO;
import br.com.security.dto.request.TaskUpdateDTO;
import br.com.security.dto.send.TaskSendDTO;
import br.com.security.service.TaskService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/task")
@Tag(name = "Task Controller", description = "EndPoints referente a Tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<TaskSendDTO>> get(){
        List<TaskSendDTO> list = service.get();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskSendDTO> get(@PathVariable Long id){
        TaskSendDTO dto = service.findById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<TaskRequestDTO> post(@RequestBody @Valid TaskRequestDTO dto){
        TaskRequestDTO created = service.post(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(dto.id())
                .toUri();

        return ResponseEntity.created(uri).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskSendDTO> post(@RequestBody @Valid TaskUpdateDTO dto,
                                            @PathVariable Long id) {
        TaskSendDTO sendDTO = service.update(id,dto);
        return ResponseEntity.ok(sendDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.ok("Apagado com sucesso!");
    }
}
