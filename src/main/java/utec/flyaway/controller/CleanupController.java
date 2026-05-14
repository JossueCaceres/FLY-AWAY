package utec.flyaway.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import utec.flyaway.service.BookingService;
import utec.flyaway.service.FlightService;
import utec.flyaway.service.UserService;

@RestController
@RequestMapping("/cleanup")
public class CleanupController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private FlightService flightService;

    @Autowired
    private UserService userService;

    @DeleteMapping
    public ResponseEntity<Void> limpiar() {
        bookingService.deleteAll();
        flightService.deleteAll();
        userService.deleteAll();
        return ResponseEntity.ok().build();
    }
}
