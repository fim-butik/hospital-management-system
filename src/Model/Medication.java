package Model;

import java.io.Serializable;

public class Medication implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String ID;
	private String Name;
	private String Description;
	private int Quantity;
	
	Medication(){
		
	}
	
	Medication(String ID, String Name){
		this.ID = ID;
		this.Name = Name;
	}
	
	Medication(String ID, String Name, String Description, int Quantity){
		this.ID = ID;
		this.Name = Name;
		this.Description = Description;
		this.Quantity = Quantity;
	}
	
	public String toString(){
		return ("ID: " + ID + ", Name: " + Name + ", Description: " + Description + ", Quantity: " + Quantity);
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
	
	public String getDescription() {
		return Description;
	}
	
	public void setDescription(String description) {
		Description = description;
	}
	
	public int getQuantity() {
		return Quantity;
	}
	
	public void setQuantity(int quantity) {
		Quantity = quantity;
	}
	
}
