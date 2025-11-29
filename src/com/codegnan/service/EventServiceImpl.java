package com.codegnan.service;

import java.util.List;

import com.codegnan.DAO.EventDAO;
import com.codegnan.DAO.EventDOAImpl;
import com.codegnan.Exception.EventNotFoundException;
import com.codegnan.Model.Event;

public class EventServiceImpl implements EventService{
	EventDAO dao= new EventDOAImpl();
	@Override
	public void addEvent(Event event) {
		dao.save(event);
		
	}

	@Override
	public List<Event> getAllEvent() {
		
		return dao.findAll();
	}

	@Override
	public Event getEventById(int id) throws EventNotFoundException {
		return dao.findById(id);
	}

	@Override
	public Event updateEvent(Event event) throws EventNotFoundException {
		return dao.update(event);
	
	}

	@Override
	public void deleteEvent(int id) throws EventNotFoundException {
		dao.deleteById(id);
		
	}

	@Override
	public Event updateEmployee(Event event) throws EventNotFoundException {
		// TODO Auto-generated method stub
		return null;
	}
		
	}



