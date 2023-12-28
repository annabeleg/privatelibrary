package cz.cvut.ear.privatelib.rest;

import cz.cvut.ear.privatelib.model.Cart;
import cz.cvut.ear.privatelib.model.Reservation;
import cz.cvut.ear.privatelib.service.ReservationService;
import cz.cvut.ear.privatelib.service.UserService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private final ReservationService reservationService;

    private final UserService userService;


    public ReservationController(ReservationService reservationService, UserService userService) {
        this.reservationService = reservationService;
        this.userService = userService;
    }

    public ResponseEntity<Void> createReservation(@RequestBody(required = false) Cart cart) {
        final Cart forReservation = cart;
        final Reservation reservation = reservationService.create(forReservation);
        final HttpHeaders headers = RestUtils.createLocationHeaderFromCurrentUri("/{id}", reservation.getId());
        return new ResponseEntity<>(headers, HttpStatus.CREATED);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Reservation getReservation(@PathVariable Integer id) {
        final Reservation order = reservationService.find(id);
        if (order == null) {
            //Нужен exception - пиздим или нет?
            throw new RuntimeException();
        }
        return order;
    }
}
