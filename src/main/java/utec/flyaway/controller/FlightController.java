package utec.flyaway.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import utec.flyaway.dto.*;
import utec.flyaway.entity.AppUser;
import utec.flyaway.service.BookingService;
import utec.flyaway.service.FlightService;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/flights")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @Autowired
    private BookingService bookingService;

    @PostMapping("/create")
    public ResponseEntity<NewIdDTO> crear(@Valid @RequestBody NewFlightRequestDTO dto) {
        var vuelo = flightService.create(dto);
        return ResponseEntity.status(201).body(new NewIdDTO(vuelo.getId().toString()));
    }

    @PostMapping("/create-many")
    public ResponseEntity<Void> crearMuchos(@RequestBody NewFlightManyRequestDTO dto) {
        flightService.createManyAsync(dto.inputs());
        return ResponseEntity.status(201).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FlightItemDTO> obtenerPorId(@PathVariable UUID id) {
        var f = flightService.findById(id);
        return ResponseEntity.ok(new FlightItemDTO(
                f.getId().toString(), f.getAirlineName(), f.getFlightNumber(),
                f.getEstDepartureTime(), f.getEstArrivalTime(), f.getAvailableSeats()
        ));
    }

    @GetMapping("/search")
    public ResponseEntity<FlightSearchResponseDTO> buscar(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName,
            @RequestParam(required = false) String estDepartureTimeFrom,
            @RequestParam(required = false) String estDepartureTimeTo
    ) {
        Instant desde = estDepartureTimeFrom != null ? Instant.parse(estDepartureTimeFrom) : null;
        Instant hasta = estDepartureTimeTo != null ? Instant.parse(estDepartureTimeTo) : null;

        List<FlightItemDTO> items = flightService.search(flightNumber, airlineName, desde, hasta)
                .stream().map(f -> new FlightItemDTO(
                        f.getId().toString(), f.getAirlineName(), f.getFlightNumber(),
                        f.getEstDepartureTime(), f.getEstArrivalTime(), f.getAvailableSeats()
                )).toList();

        return ResponseEntity.ok(new FlightSearchResponseDTO(items));
    }

    @PostMapping("/book")
    public ResponseEntity<NewIdDTO> reservar(@Valid @RequestBody FlightBookRequestDTO dto,
                                              Authentication auth) {
        var usuario = (AppUser) auth.getPrincipal();
        var reserva = bookingService.book(usuario, UUID.fromString(dto.flightId()));
        return ResponseEntity.ok(new NewIdDTO(reserva.getId().toString()));
    }

    @GetMapping("/book/{id}")
    public ResponseEntity<BookingResponseDTO> obtenerReserva(@PathVariable UUID id,
                                                              Authentication auth) {
        var reserva = bookingService.findById(id);
        return ResponseEntity.ok(new BookingResponseDTO(
                reserva.getId().toString(),
                reserva.getBookingDate(),
                reserva.getFlight().getId().toString(),
                reserva.getFlight().getFlightNumber(),
                reserva.getUser().getId().toString(),
                reserva.getUser().getFirstName(),
                reserva.getUser().getLastName(),
                reserva.getFlight().getEstDepartureTime(),
                reserva.getFlight().getEstArrivalTime()
        ));
    }
}
