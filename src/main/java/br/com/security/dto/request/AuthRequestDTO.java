package br.com.security.dto.request;

import jakarta.validation.constraints.NotBlank;

public record AuthRequestDTO(
        @NotBlank(message = "O campo de login não pode ser null")
        String login,

        @NotBlank(message = "O campo de senha não pode ser null")
        String password) {
}
