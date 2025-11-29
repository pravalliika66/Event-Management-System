package com.codegnan.DAO;

import java.util.List;

import com.codegnan.Exception.EventNotFoundException;
import com.codegnan.Model.Event;


public interface EventDAO {

	public void save(Event event); //create or save event
	public List<Event> findAll(); //show all events
	// search the event by id
public Event findById(int id) throws EventNotFoundException;
	
	//update the employee through id
	public Event update(Event event) throws EventNotFoundException;
	
	//declare the employee using id
	public void deleteById(int id) throws EventNotFoundException;
}
