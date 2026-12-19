package Model;

import java.io.Serializable;

public class HospitalRoom implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String ID;
	private int num;
	private int Floor; 
	private boolean isOccupied;
	private HospitalEquipment equipment;
	private boolean isEquipd;
	
	HospitalRoom(){
		
	}
	
	HospitalRoom(String ID, int num){
		this.ID = ID;
		this.num = num;
	}
	
	HospitalRoom(String ID, int num, int Floor, boolean isOccupied, HospitalEquipment equipment, boolean isEquipd){
		this.ID = ID;
		this.num = num;
		this.Floor = Floor;
		this.isOccupied = isOccupied;
		this.equipment = equipment;
		this.isEquipd = isEquipd;	
	}
	public String getID() {
		return ID;
	}
	
	public void setID(String ID) {
		this.ID = ID;
	}
	
	public int getNum() {
		return num;
	}
	
	public void setNum(int num) {
		this.num = num;
	}
	
	public int getFloor() {
		return Floor;
	}
	
	public void setFloor(int floor) {
		Floor = floor;
	}
	
	public boolean isOccupied() {
		return isOccupied;
	}
	
	public void setOccupied(boolean isOccupied) {
		this.isOccupied = isOccupied;
	}
	
	public HospitalEquipment getEquipment() {
		return equipment;
	}
	
	public void setEquipment(HospitalEquipment equipment) {
		this.equipment = equipment;
		isEquipd = true;
	}
	
	public boolean isEquipd() {
		return isEquipd;
	}
	
	void ToString(){
		System.out.println("ID: " + ID + ", Num: " + num + ", Floor: " + Floor + ", isOccupied: " + isOccupied + ", isEquipd: " + isEquipd);
	}
	
}
