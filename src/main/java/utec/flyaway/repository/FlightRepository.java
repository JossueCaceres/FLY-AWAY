package utec.flyaway.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import utec.flyaway.entity.Flight;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface FlightRepository extends JpaRepository<Flight, UUID> {

    boolean existsByFlightNumber(String flightNumber);

    @Query("SELECT f FROM Flight f WHERE " +
           "(:flightNumber IS NULL OR UPPER(f.flightNumber) LIKE UPPER(CONCAT('%', :flightNumber, '%'))) AND " +
           "(:airlineName IS NULL OR UPPER(f.airlineName) LIKE UPPER(CONCAT('%', :airlineName, '%'))) AND " +
           "(:fromDate IS NULL OR f.estDepartureTime >= :fromDate) AND " +
           "(:toDate IS NULL OR f.estDepartureTime <= :toDate)")
    List<Flight> search(@Param("flightNumber") String flightNumber,
                        @Param("airlineName") String airlineName,
                        @Param("fromDate") Instant fromDate,
                        @Param("toDate") Instant toDate);
}

