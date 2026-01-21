package rest.api.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import rest.api.bindings.Passenger;
import rest.api.bindings.Ticket;
@Service
public class TicketServiceImpl implements TicketService {

	Map<Integer, Ticket> map = new HashMap<Integer, Ticket>();
	@Override
	public Ticket bookTicket(Passenger p) {
		
		Ticket t = new Ticket();
		Random r = new Random();
		int id = r.nextInt(1000);
		t.setTicketId(id);
		BeanUtils.copyProperties(p, t);
		t.setStatus("CONFIRMED....");
		map.put(id, t);
		return t;
	}

	@Override
	public Collection<Ticket> getAllTickets() {
		// TODO Auto-generated method stub
		return map.values();
	}
}
