package utec.flyaway.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import utec.flyaway.entity.Booking;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {

    @Query("SELECT b FROM Booking b JOIN FETCH b.flight JOIN FETCH b.user WHERE b.id = :id")
    Optional<Booking> findByIdWithDetails(@Param("id") UUID id);

    @Query("SELECT b FROM Booking b JOIN b.flight f WHERE b.user.id = :userId " +
           "AND f.estDepartureTime < :arrivalTime AND f.estArrivalTime > :departureTime")
    List<Booking> findOverlapping(@Param("userId") UUID userId,
                                  @Param("departureTime") Instant departureTime,
                                  @Param("arrivalTime") Instant arrivalTime);
}


