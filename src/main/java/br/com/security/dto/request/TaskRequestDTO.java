package br.com.security.dto.request;

import br.com.security.enums.PriorityTask;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

public record TaskRequestDTO(

        @JsonIgnore
        Long id,

        @NotBlank(message = "O campo de titulo não pode ser nulo")
        @Length(min = 2, max = 255)
        String title,

        @NotBlank(message = "O campo de descrição não pode ser nulo")
        @Length(min = 2, max = 255)
        String description,

        @NotNull(message = "Temos que ter a prioridade")
        PriorityTask priority
) {
}
