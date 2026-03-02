package main;

import java.util.HashMap;
import java.util.Map;

//manages a collection of appts, supporting adding, deleting, and retrieving appts
public class AppointmentService {
	//in-memory data structure to store appts by ID
	private final Map<String, Appointment> appointments = new HashMap<>();

	//adds appt to service and ensures it is unique
	public void addAppointment(Appointment appointment) {
	if (appointments.containsKey(appointment.getAppointmentId())) {
	throw new IllegalArgumentException("Appointment with this ID already exists.");
	}
	appointments.put(appointment.getAppointmentId(), appointment);
	}

	//deletes appt using appt ID
	public void deleteAppointment(String appointmentId) {
	if (!appointments.containsKey(appointmentId)) {
	throw new IllegalArgumentException("Appointment ID does not exist.");
	}
	appointments.remove(appointmentId);
	}

	//retrieves appt by ID
	public Appointment getAppointment(String appointmentId) {
	return appointments.get(appointmentId);
	}
}
