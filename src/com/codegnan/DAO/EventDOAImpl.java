package com.codegnan.DAO;

import java.util.ArrayList;
import java.util.List;

import com.codegnan.Exception.EventNotFoundException;
import com.codegnan.Model.Event;


public class EventDOAImpl implements EventDAO {
	List<Event>EventList=new ArrayList<>();
	@Override
	public void save(Event event) {
		EventList.add(event);
		
	}

	@Override
	public List<Event> findAll() {
	
		return EventList;
	}

	@Override
	public Event findById(int id) throws EventNotFoundException {
		for(Event e:EventList) {
			if(e.getId()==id) {
				return e;
			}
		}
		throw new EventNotFoundException("Event with id:"+id+ "Not found");
		
	}

	@Override
	public Event update(Event event) throws EventNotFoundException {
		for(int i=0;i<EventList.size();i++) {
			if(EventList.get(i).getId()==event.getId()) {
				EventList.set(i, event);
				return event;
			}
		}
		throw new EventNotFoundException("Event with id:"+event.getId()+"Not found cannot Update");
		
	}

	@Override
	public void deleteById(int id) throws EventNotFoundException {
		boolean found=false;
		for(int i=0;i<EventList.size();i++) {
			if(EventList.get(i).getId()==id) {
				EventList.remove(i);
				found=true;
				break;
			}
		}
		if(!found) {
			throw new EventNotFoundException("Event with id:"+id+"Not found cannot delete");
		
			}

		}
	}
