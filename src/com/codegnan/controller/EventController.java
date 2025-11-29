package com.codegnan.controller;

import java.util.List;

import com.codegnan.Exception.EventNotFoundException;
import com.codegnan.Model.Event;
import com.codegnan.service.EventService;
import com.codegnan.service.EventServiceImpl;

public class EventController {

	public static void main(String[] args) {
		EventService service = new EventServiceImpl();
		
		service.addEvent(new Event (1, "Marriage","HYD", "20/12", "varsha" ));
		service.addEvent(new Event (2, "Office Gathering","Banglore", "22/12", "varsha" ));
		service.addEvent(new Event (3, "Reunion","Vizag", "23/12", "varsha" ));
		service.addEvent(new Event (4, "Birthady","Chennai", "28/12", "varsha" ));
		System.out.println("Event added Succesfully");
		System.out.println("----------------------------------------");
		List<Event>events= service.getAllEvent();
		for(Event evt:events) {
			System.out.println(evt);
			
		}
		//get event by id 3
		System.out.println("Fetching Event with ID:3");
		try {
			Event fetchEvent= service.getEventById(3);
			System.out.println(fetchEvent);
		} catch (EventNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//update event with id
		try {
			Event updated= service.updateEvent(new Event (2, "Official Meeting", "banglore", "19/12", "varsha"));
			System.out.println("Updated event :" + updated);
		} catch (EventNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//delete event by id
		try {
			service.deleteEvent(4);
			System.out.println("Event Deleted Succesfully");
		} catch (EventNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("After all modifications Employee list");
		System.out.println("----------------------------------------");
		List<Event>event= service.getAllEvent();
		for(Event evt:event) {
			System.out.println(evt);
		}
	}

}
