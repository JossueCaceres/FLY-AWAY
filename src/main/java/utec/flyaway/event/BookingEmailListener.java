package utec.flyaway.event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;

@Component
public class BookingEmailListener {

    private static final Logger log = LoggerFactory.getLogger(BookingEmailListener.class);

    @EventListener
    public void onBookingCreated(BookingCreatedEvent event) {
        var reserva = event.getBooking();
        var vuelo = reserva.getFlight();
        var usuario = reserva.getUser();

        var salida = DateTimeFormatter.ISO_INSTANT.format(vuelo.getEstDepartureTime());
        var llegada = DateTimeFormatter.ISO_INSTANT.format(vuelo.getEstArrivalTime());
        var fechaReserva = DateTimeFormatter.ISO_INSTANT.format(reserva.getBookingDate());

        var contenido = String.format(
                "Hola %s %s,%n%n" +
                "¡Tu reserva fue realizada con éxito!%n%n" +
                "La reserva es para el vuelo %s con fecha de salida %s y fecha de llegada %s.%n%n" +
                "La reserva fue registrada el %s.%n%n" +
                "¡Buen viaje!%n" +
                "Fly Away Travel%n",
                usuario.getFirstName(), usuario.getLastName(),
                vuelo.getFlightNumber(), salida, llegada, fechaReserva
        );

        try {
            Files.writeString(Path.of("flight_booking_email_" + reserva.getId() + ".txt"), contenido);
        } catch (IOException e) {
            log.error("No se pudo generar el email de confirmación: {}", e.getMessage());
        }
    }
}

