package Model;

import java.io.Serializable;

public class HospitalEquipment implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String ID;
	private String Name;
	private String Type;
	
	HospitalEquipment(){
		
	}
	
	HospitalEquipment(String Name){
		this.Name = Name;
	}
	
	HospitalEquipment(String ID, String Name, String Type){
		this.ID = ID;
		this.Name = Name;
		this.Type = Type;
	}
	
	public String ToString(){
		return ("ID: " + ID + ", Name: " + Name + ", Type: " + Type);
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
	
	public String getType() {
		return Type;
	}
	
	public void setType(String type) {
		Type = type;
	}
	

}
