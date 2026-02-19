package br.com.security.dto.request;

import br.com.security.enums.PriorityTask;
import br.com.security.enums.TaskStatus;


public record TaskUpdateDTO(
        String title,
        String description,
        TaskStatus status,
        PriorityTask priority
) {
}
