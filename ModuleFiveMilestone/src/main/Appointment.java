package main;

import java.util.Date;

//Appointment class represents one appointment object
public class Appointment {
	private final String appointmentId; //unique appt ID
	private Date appointmentDate; //date of appt (current date and later)
	private String description; //appointment description


	public Appointment(String appointmentId, Date appointmentDate, String description) {
	
	//validates appt ID
	if (appointmentId == null || appointmentId.length() > 10) {
	throw new IllegalArgumentException("Appointment ID must not be null and must be 10 characters or less.");
	}
	
	//Validate appt date
	if (appointmentDate == null || appointmentDate.before(new Date())) {
	throw new IllegalArgumentException("Appointment date must not be null and cannot be in the past.");
	}
	
	//Validate description
	if (description == null || description.length() > 50) {
	throw new IllegalArgumentException("Description must not be null and must be 50 characters or less.");
	}

	//assign values if validations all pass
	this.appointmentId = appointmentId;
	this.appointmentDate = appointmentDate;
	this.description = description;
	}

	//updates appt ID
	public String getAppointmentId() {
	return appointmentId;
	}

	//returns appt date
	public Date getAppointmentDate() {
	return appointmentDate;
	}

	//updates appt date and validates the new date is current or later
	public void setAppointmentDate(Date appointmentDate) {
	if (appointmentDate == null || appointmentDate.before(new Date())) {
	throw new IllegalArgumentException("Appointment date must not be null and cannot be in the past.");
	}
	this.appointmentDate = appointmentDate;
	}

	//returns appt description 
	public String getDescription() {
	return description;
	}

	//updates description and validates it meets criteria of not being null and having <= 50 chars
	public void setDescription(String description) {
	if (description == null || description.length() > 50) {
	throw new IllegalArgumentException("Description must not be null and must be 50 characters or less.");
	}
	this.description = description;
	}
}
