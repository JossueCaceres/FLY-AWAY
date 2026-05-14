package utec.flyaway.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import utec.flyaway.dto.NewFlightRequestDTO;
import utec.flyaway.entity.Flight;
import utec.flyaway.repository.FlightRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class FlightService {

    @Autowired
    private FlightRepository flightRepository;

    @Transactional
    public Flight create(NewFlightRequestDTO dto) {
        if (!dto.estDepartureTime().isBefore(dto.estArrivalTime()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La hora de salida debe ser antes que la de llegada");

        if (flightRepository.existsByFlightNumber(dto.flightNumber()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ya existe un vuelo con ese número");

        var vuelo = new Flight();
        vuelo.setAirlineName(dto.airlineName());
        vuelo.setFlightNumber(dto.flightNumber());
        vuelo.setEstDepartureTime(dto.estDepartureTime());
        vuelo.setEstArrivalTime(dto.estArrivalTime());
        vuelo.setAvailableSeats(dto.availableSeats());
        return flightRepository.save(vuelo);
    }

    @Async
    public void createManyAsync(List<NewFlightRequestDTO> lista) {
        for (var dto : lista) {
            try { create(dto); } catch (Exception ignored) {}
        }
    }

    public Flight findById(UUID id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vuelo no encontrado"));
    }

    public List<Flight> search(String flightNumber, String airlineName, Instant desde, Instant hasta) {
        return flightRepository.search(flightNumber, airlineName, desde, hasta);
    }

    @Transactional
    public void deleteAll() {
        flightRepository.deleteAll();
    }
}
