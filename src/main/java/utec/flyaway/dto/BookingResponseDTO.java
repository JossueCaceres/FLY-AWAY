package utec.flyaway.dto;

import java.time.Instant;

public record BookingResponseDTO(
        String id,
        Instant bookingDate,
        String flightId,
        String flightNumber,
        String customerId,
        String customerFirstName,
        String customerLastName,
        Instant estDepartureTime,
        Instant estArrivalTime
) {}

