package Model;

import java.io.Serializable;

public class Patient implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String Name;
	private String ID;
	private boolean IsMedicated;
	private Medication medication;
	
	Patient(){
		
	}
	
	public Patient(String ID, String Name){
		this.Name = Name;
		this.ID = ID;
	}
	
	Patient(String Name, String ID, boolean IsMedicated, Medication medication){
		this.Name = Name;
		this.ID = ID;
		this.IsMedicated = IsMedicated;
		this.medication = medication;
	}
	
	public String toString(){
		String pInfo = ("Name: " + Name + ", ID: " + ID + ", IsMedicated: " + IsMedicated);
		if (IsMedicated && medication != null) {
			pInfo += (" Medication Details -> ");
			pInfo += medication.toString();
		}
		return pInfo;
	}
	
	public String getName() {
		return Name;
	}
	
	public void setName(String name) {
		Name = name;
	}
	
	public String getID() {
		return ID;
	}
	
	public void setID(String ID) {
		this.ID = ID;
	}
	
	public boolean isMedicated() {
		return IsMedicated;
	}
	
	public void setMedicated(Medication medication){
		IsMedicated = true;
		this.medication = medication;
	}
	

}
