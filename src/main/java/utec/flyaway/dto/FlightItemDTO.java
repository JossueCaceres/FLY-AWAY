package utec.flyaway.dto;

import java.time.Instant;

public record FlightItemDTO(
        String id,
        String airlineName,
        String flightNumber,
        Instant estDepartureTime,
        Instant estArrivalTime,
        Integer availableSeats
) {}

