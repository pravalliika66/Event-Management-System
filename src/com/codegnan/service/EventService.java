package com.codegnan.service;
import java.util.List;

import com.codegnan.Exception.EventNotFoundException;
import com.codegnan.Model.Event;
public interface EventService {
	public void addEvent(Event event);
	public List<Event> getAllEvent();
	public Event getEventById(int id) throws EventNotFoundException;
	public Event updateEmployee(Event event) throws EventNotFoundException;
	public void deleteEvent(int id) throws EventNotFoundException;
	Event updateEvent(Event event) throws EventNotFoundException;
	}

