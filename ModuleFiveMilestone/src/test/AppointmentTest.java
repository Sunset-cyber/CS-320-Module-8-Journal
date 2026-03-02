package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.Date;

import main.Appointment;

//unit tests for the Appointment class, verifying all object constraints
public class AppointmentTest {
	
	//tests if valid appt is created successfully
	@Test
	public void testValidAppointmentCreation() {
	Date futureDate = new Date(System.currentTimeMillis() + 100000);
	Appointment appointment = new Appointment("12345", futureDate, "Doctor visit");
	assertEquals("12345", appointment.getAppointmentId());
	assertEquals(futureDate, appointment.getAppointmentDate());
	assertEquals("Doctor visit", appointment.getDescription());
	}

	//tests invalid appt ID's
	@Test
	public void testInvalidAppointmentId() {
	Date futureDate = new Date(System.currentTimeMillis() + 100000);
	assertThrows(IllegalArgumentException.class, () -> {
	new Appointment(null, futureDate, "Description");
	});
	assertThrows(IllegalArgumentException.class, () -> {
	new Appointment("12345678901", futureDate, "Description");
	});
	}

	//tests invalid appt dates (null and past)
	@Test
	public void testInvalidAppointmentDate() {
	Date pastDate = new Date(System.currentTimeMillis() - 100000);
	assertThrows(IllegalArgumentException.class, () -> {
	new Appointment("12345", pastDate, "Description");
	});
	assertThrows(IllegalArgumentException.class, () -> {
	new Appointment("12345", null, "Description");
	});
	}

	//tests invalid descriptions (null and > 50 chars)
	@Test
	public void testInvalidDescription() {
	Date futureDate = new Date(System.currentTimeMillis() + 100000);
	assertThrows(IllegalArgumentException.class, () -> {
	new Appointment("12345", futureDate, null);
	});
	assertThrows(IllegalArgumentException.class, () -> {
	new Appointment("12345", futureDate, "This description is definitely more than fifty characters long and invalid.");
	});
	}
}
