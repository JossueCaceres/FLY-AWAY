package utec.flyaway.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.Instant;

public record NewFlightRequestDTO(
        @NotBlank(message = "El nombre de aerolínea es obligatorio")
        String airlineName,

        @NotBlank(message = "El número de vuelo es obligatorio")
        @Pattern(regexp = "^[A-Z]{2,3}[0-9]{3}$", message = "El número de vuelo debe tener 2-3 letras mayúsculas seguidas de 3 dígitos (ej: AA448)")
        String flightNumber,

        @NotNull(message = "La hora de salida es obligatoria")
        Instant estDepartureTime,

        @NotNull(message = "La hora de llegada es obligatoria")
        Instant estArrivalTime,

        @NotNull(message = "Los asientos disponibles son obligatorios")
        @Min(value = 1, message = "Debe haber al menos 1 asiento disponible")
        Integer availableSeats
) {}
