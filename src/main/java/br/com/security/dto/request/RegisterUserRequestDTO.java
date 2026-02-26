package br.com.security.dto.request;

import br.com.security.enums.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record RegisterUserRequestDTO(
        @Email
        @NotBlank(message = "O campo de e-mail é obrigatório")
        String email,

        @NotBlank(message = "O campo de login é obrigatório")
        String login,

        @NotBlank(message = "O campo de senha é obrigatório e deve conter no mínimo 8 caracteres")
        @Pattern(
                regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d).{8,}$",
                message = "A senha deve conter letra maiúscula, minúscula e número"
        )
        String password,

        @NotNull(message = "precisamos do cargo do usuario")
        UserRole role
) {
}
