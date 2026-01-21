package rest.api.restcontroller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import rest.api.bindings.Passenger;
import rest.api.bindings.Ticket;
import rest.api.service.TicketService;

@RestController
public class TicketRestController {
    @Autowired
	private TicketService ts;
    @PostMapping("/ticket")
    public ResponseEntity<Ticket> bookTicket(@RequestBody Passenger p) {
    	Ticket ticket =  ts.bookTicket(p);
    	return new ResponseEntity<>(ticket, HttpStatus.CREATED);
    }
    @GetMapping("/tickets")
    public ResponseEntity<Collection<Ticket>> getTickets() {
    	Collection<Ticket> t = ts.getAllTickets();
    	return new ResponseEntity<>(t, HttpStatus.OK);
    }
}
