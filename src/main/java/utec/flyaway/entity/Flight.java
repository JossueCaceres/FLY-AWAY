package utec.flyaway.entity;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "flights")
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String airlineName;

    @Column(nullable = false, unique = true)
    private String flightNumber;

    @Column(nullable = false)
    private Instant estDepartureTime;

    @Column(nullable = false)
    private Instant estArrivalTime;

    @Column(nullable = false)
    private Integer availableSeats;

    public UUID getId() { return id; }
    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) { this.airlineName = airlineName; }
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
    public Instant getEstDepartureTime() { return estDepartureTime; }
    public void setEstDepartureTime(Instant estDepartureTime) { this.estDepartureTime = estDepartureTime; }
    public Instant getEstArrivalTime() { return estArrivalTime; }
    public void setEstArrivalTime(Instant estArrivalTime) { this.estArrivalTime = estArrivalTime; }
    public Integer getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(Integer availableSeats) { this.availableSeats = availableSeats; }
}


