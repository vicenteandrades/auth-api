package br.com.security.dto.send;

import br.com.security.enums.PriorityTask;
import br.com.security.enums.TaskStatus;


import java.time.LocalDateTime;

public record TaskSendDTO(
      String title,
      String description,
      TaskStatus status,
      PriorityTask priority,
      LocalDateTime createdAt)
{}
