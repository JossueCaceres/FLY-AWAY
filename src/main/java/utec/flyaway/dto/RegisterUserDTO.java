package utec.flyaway.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record RegisterUserDTO(
        @NotBlank(message = "El nombre es obligatorio")
        @Pattern(regexp = "^.*[A-Z].*$", message = "El nombre debe contener al menos una letra mayúscula (A-Z)")
        String firstName,

        @NotBlank(message = "El apellido es obligatorio")
        @Pattern(regexp = "^.*[A-Z].*$", message = "El apellido debe contener al menos una letra mayúscula (A-Z)")
        String lastName,

        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El email no tiene un formato válido")
        String email,

        @NotBlank(message = "La contraseña es obligatoria")
        @Pattern(
                regexp = "^(?=.*[a-zA-Z])(?=.*[0-9]).{8,}$",
                message = "La contraseña debe tener mínimo 8 caracteres, al menos una letra y un número"
        )
        String password
) {}
