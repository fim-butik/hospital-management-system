package Model;

import java.io.Serializable;
import java.util.ArrayList;

public class HospitalFarmacy implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String ID;
	private String Name;
	private int Floor;
	private ArrayList<Medication> medicines;
	
	HospitalFarmacy(){
		
	}
	
	HospitalFarmacy(String Name, int Floor){
		this.Name = Name;
		this.Floor = Floor;
	}
	
	HospitalFarmacy(String ID, String Name, int Floor, ArrayList<Medication> medicines){
		this.ID = ID;
		this.Name = Name;
		this.Floor = Floor;
		this.medicines = medicines;
	}
	
	public String toString(){
		String fInfo = ("ID: " + ID + ", Name: " + Name + ", Floor: " + Floor);
		for(Medication med : medicines){
			fInfo += med.toString();
		}
		return fInfo;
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
	
	public int getFloor() {
		return Floor;
	}
	
	public void setFloor(int floor) {
		Floor = floor;
	}
	
	public ArrayList<Medication> getMedicines() {
		return medicines;
	}
	
	public void setMedicenes(String ID, String Name, String Description, int Quantity) {
		if(this.medicines == null){
			this.medicines = new ArrayList<Medication>();
		}
		this.medicines.add(new Medication(ID, Name, Description, Quantity));
	}

}
