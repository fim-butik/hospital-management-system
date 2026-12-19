package Model;

import java.io.Serializable;

public class Appointment implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String ID;
	private Patient patient;
	private Doctor doctor;
	private String Date;
	private double price;
	private boolean prescribed;
	private boolean completed;
	private boolean equipment;
	private boolean helper;
	
	Appointment(){
		
	}
	
	Appointment(String ID, Patient patient, Doctor doctor, String Date){
		this.ID = ID;
		this.patient = patient;
		this.doctor = doctor;
		this.Date = Date;
		this.price = 0.0;
		this.prescribed = false;
		this.completed = false;
		this.equipment = false;
		this.helper = false;
	}
	
	public Appointment(String ID, Patient patient, Doctor doctor, String Date, double price,boolean prescribed, boolean equipment, boolean helper){
		this.ID = ID;
		this.patient = patient;
		this.doctor = doctor;
		this.Date = Date;
		this.price = price;
		this.prescribed = prescribed;
		this.completed = false;
		this.equipment = equipment;
		this.helper = helper;
	}
	
	public String toString(){
		String aInfo = ("Appointment ID: " + ID + ", Date: " + Date + ", Price: " + price + ", Prescribed: " + prescribed + ", Completed: " + completed + ", Equipment Needed: " + equipment);
		aInfo += (" Patient Details -> ");
		aInfo +=  patient.toString();
		aInfo += (" Doctor Details -> ");
		aInfo += doctor.toString();
		return aInfo;
	}
	
	public String getID() {
		return ID;
	}
	
	public void setID(String ID) {
		this.ID = ID;
	}
	
	public Patient getPatient() {
		return patient;
	}
	
	public void setPatient(Patient patient) {
		this.patient = patient;
	}
	
	public HospitalStaff getDoctor() {
		return doctor;
	}
	
	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}
	
	public String getDate() {
		return Date;
	}
	
	public void setDate(String date) {
		Date = date;
	}
	
	public double getPrice() {
		return price;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	
	public boolean isPrescribed() {
		return prescribed;
	}
	
	public void setPrescribed(Medication medication){ 
		this.prescribed = true;
		doctor.prescribeMedication(patient, medication);
	}
	
	public boolean isCompleted() {
		return completed;
	}
	
	public void setCompleted() {
		this.completed = true;
		doctor.FinishAppointment();
	}
	
	public boolean isEquipment() {
		return equipment;
	}
		
	public void setEquipment(boolean equipment) {
		this.equipment = equipment;
	}
	
	public boolean isHelper() {
		return helper;
	}
	
	public void setHelper() {
		Nurse nurse = new Nurse("Helper Nurse", "NUR-001", 3000.0, true);
		this.helper = true;
		nurse.Work();
	}
	
	public double calculateCost() {
		double total = price;
		if (equipment) total += 150.0;
		if (helper) total += 100.0;
		if (patient.isMedicated()) total += 50.0;
		if (helper && equipment) total -= 20.0;
		return total;
	}
	
	

}
