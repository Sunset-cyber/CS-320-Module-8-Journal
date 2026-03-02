package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.Date;

import main.Appointment;
import main.AppointmentService;

//unit tests for the AppointmentService class, verifying adding, deleting, and handling duplicates
public class AppointmentServiceTest {
	
	//tests adding a valid appt
	@Test
	public void testAddAppointment() {
	AppointmentService service = new AppointmentService();
	Date futureDate = new Date(System.currentTimeMillis() + 100000);
	Appointment appointment = new Appointment("12345", futureDate, "Checkup");


	service.addAppointment(appointment);
	assertEquals(appointment, service.getAppointment("12345"));
	}

	//tests duplicate appt ID's are not allowed
	@Test
	public void testAddDuplicateAppointmentId() {
	AppointmentService service = new AppointmentService();
	Date futureDate = new Date(System.currentTimeMillis() + 100000);
	Appointment appointment1 = new Appointment("12345", futureDate, "Checkup");
	Appointment appointment2 = new Appointment("12345", futureDate, "Follow-up");


	service.addAppointment(appointment1);
	assertThrows(IllegalArgumentException.class, () -> {
	service.addAppointment(appointment2);
	});
	}

	//tests deleting an existing appt
	@Test
	public void testDeleteAppointment() {
	AppointmentService service = new AppointmentService();
	Date futureDate = new Date(System.currentTimeMillis() + 100000);
	Appointment appointment = new Appointment("12345", futureDate, "Checkup");


	service.addAppointment(appointment);
	service.deleteAppointment("12345");
	assertNull(service.getAppointment("12345"));
	}

	//tests deleting a non-existent appt
	@Test
	public void testDeleteNonExistentAppointment() {
	AppointmentService service = new AppointmentService();
	assertThrows(IllegalArgumentException.class, () -> {
	service.deleteAppointment("99999");
	});
	}
}
