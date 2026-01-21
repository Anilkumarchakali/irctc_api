package rest.api.service;

import java.util.Collection;

import rest.api.bindings.Passenger;
import rest.api.bindings.Ticket;

public interface TicketService {

	public Ticket bookTicket(Passenger p);
	public Collection<Ticket> getAllTickets();
}
