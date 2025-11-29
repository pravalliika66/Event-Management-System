package com.codegnan.Model;

public class Event {
private int id;
private String name;
private String location;
private String date;
private String Organizer_name;
public Event() {
	super();
	// TODO Auto-generated constructor stub
}
public Event(int id, String name, String location, String date, String organizer_name) {
	super();
	this.id = id;
	this.name = name;
	this.location = location;
	this.date = date;
	Organizer_name = organizer_name;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getLocation() {
	return location;
}
public void setLocation(String location) {
	this.location = location;
}
public String getDate() {
	return date;
}
public void setDate(String date) {
	this.date = date;
}
public String getOrganizer_name() {
	return Organizer_name;
}
public void setOrganizer_name(String organizer_name) {
	Organizer_name = organizer_name;
}
@Override
public String toString() {
	return "Event [id=" + id + ", name=" + name + ", location=" + location + ", date=" + date + ", Organizer_name="
			+ Organizer_name + "]";
}


	
}

