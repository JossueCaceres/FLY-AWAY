package utec.flyaway.dto;

import jakarta.validation.constraints.NotBlank;

public record FlightBookRequestDTO(
        @NotBlank(message = "El ID del vuelo es obligatorio")
        String flightId
) {}
