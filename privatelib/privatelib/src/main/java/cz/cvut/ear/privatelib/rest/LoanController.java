package cz.cvut.ear.privatelib.rest;

import cz.cvut.ear.privatelib.model.Loan;
import cz.cvut.ear.privatelib.model.Reservation;
import cz.cvut.ear.privatelib.service.LoanService;
import cz.cvut.ear.privatelib.service.ReservationService;
import cz.cvut.ear.privatelib.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
@RequestMapping("/api/loans")
public class LoanController {
    private final LoanService loanService;
    private final UserService userService;
    private final ReservationService reservationService;

    @Autowired
    public LoanController(LoanService loanService, UserService userService, ReservationService reservationService) {
        this.loanService = loanService;
        this.userService = userService;
        this.reservationService = reservationService;
    }

    @PostMapping(value = "/make")
    public ResponseEntity<Void> makeLoan( @RequestBody Integer reservationId) {
        Reservation reservation = reservationService.find(reservationId);
        final Loan loan = loanService.makeLoan(reservation);
        final HttpHeaders headers = RestUtils.createLocationHeaderFromCurrentUri("/{id}", loan.getId());
        return new ResponseEntity<>(headers, HttpStatus.CREATED);
    }
}
