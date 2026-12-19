package Model;

import java.io.Serializable;

public class Doctor extends HospitalStaff implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String ID;
	private String Name;
	private String Specialization;
	private double Salary;
	private boolean OnApointment;
	
	Doctor(){
		
	}
	
	Doctor(String ID, String Name, String Specialization){
		this.Name = Name;
		this.ID = ID;
		this.Specialization = Specialization;
	}
	
	Doctor(String Name, String ID, String Specialization, double Salary, boolean OnApointment){
		this.Name = Name;
		this.ID = ID;
		this.Specialization = Specialization;
		this.Salary = Salary;
		this.OnApointment = OnApointment;
	}
	
	public String toString(){
		String docInfo = ("Name: " + Name + ", ID: " + ID + ", Specialization: " + Specialization + ", Salary: " + Salary + ", OnApointment: " + OnApointment);
		return docInfo;
	}
	
	public String getID() {
		return ID;
	}
	
	public void setID(String ID) {
		this.ID = ID;
	}
	
	public String getName() {
		return Name;
	}	
	
	public void setName(String name) {
		Name = name;
	}
	
	public String getSpecialization() {
		return Specialization;
	}
	
	public void setSpecialization(String specialization) {
		Specialization = specialization;
	}
	
	public double getSalary() {
		return Salary;
	}
	
	public void setSalary(double salary) {
		Salary = salary;
	}
	
	public boolean isOnApointment() {
		return OnApointment;
	}
	
	public void prescribeMedication(Patient patient, Medication medication) {
		patient.setMedicated(medication);
	}
	
	public void Work() {
		if (!OnApointment) {
			System.out.println("Doctor " + Name + " is working.");
		} else {
			System.out.println("Doctor " + Name + " is currently on an appointment.");
		}
	}
	
	void FinishAppointment() {
		OnApointment = false;
		System.out.println("Doctor " + Name + " has finished the appointment.");
	}
	
	

}


