package utec.flyaway.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import utec.flyaway.entity.AppUser;
import utec.flyaway.entity.Booking;
import utec.flyaway.event.BookingCreatedEvent;
import utec.flyaway.repository.BookingRepository;
import utec.flyaway.repository.FlightRepository;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    @Transactional
    public Booking book(AppUser usuario, UUID flightId) {
        var vuelo = flightRepository.findById(flightId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vuelo no encontrado"));

        if (vuelo.getAvailableSeats() <= 0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No hay asientos disponibles en este vuelo");

        if (!vuelo.getEstDepartureTime().isAfter(Instant.now()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No se puede reservar un vuelo del pasado o en tránsito");

        var cruces = bookingRepository.findOverlapping(
                usuario.getId(), vuelo.getEstDepartureTime(), vuelo.getEstArrivalTime());
        if (!cruces.isEmpty())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El horario de este vuelo se cruza con una reserva existente");

        vuelo.setAvailableSeats(vuelo.getAvailableSeats() - 1);
        flightRepository.save(vuelo);

        var reserva = new Booking();
        reserva.setUser(usuario);
        reserva.setFlight(vuelo);
        reserva.setBookingDate(Instant.now().truncatedTo(ChronoUnit.MICROS));
        var guardada = bookingRepository.save(reserva);

        guardada.getFlight().getFlightNumber();
        guardada.getUser().getFirstName();

        eventPublisher.publishEvent(new BookingCreatedEvent(guardada));
        return guardada;
    }

    public Booking findById(UUID id) {
        return bookingRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Reserva no encontrada"));
    }

    @Transactional
    public void deleteAll() {
        bookingRepository.deleteAll();
    }
}
