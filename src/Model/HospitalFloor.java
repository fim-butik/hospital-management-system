package Model;

import java.io.Serializable;
import java.util.ArrayList;

public class HospitalFloor implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String ID;
	int num;
	ArrayList<HospitalRoom> rooms;
	ArrayList<HospitalEquipment> equipments;
	
	
	HospitalFloor(){
		
	}
	
	HospitalFloor(int num){
		this.num = num;
	}
	
	HospitalFloor(String ID, int num, ArrayList<HospitalRoom> rooms, ArrayList<HospitalEquipment> equipments){
		this.ID = ID;
		this.num = num;
		this.rooms = rooms;
		this.equipments = equipments;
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
	
	public ArrayList<HospitalRoom> getRooms() {
		return rooms;
	}
	
	public void setRooms(ArrayList<HospitalRoom> rooms) {
		this.rooms = rooms;
	}
	
	public ArrayList<HospitalEquipment> getEquipments() {
		return equipments;
	}
	
	public void setEquipments(ArrayList<HospitalEquipment> equipments) {
		this.equipments = equipments;
	}
	
	void ToString(){
		System.out.println("ID: " + ID + ", Floor Number: " + num);
		System.out.println("Rooms:");
		for(HospitalRoom room : rooms){
			room.ToString();
		}
		System.out.println("Equipments:");
		for(HospitalEquipment equip : equipments){
			equip.ToString();
		}
	}
	
	void AddRoom(HospitalRoom room){
		if(room.getFloor() == this.num){
			
		 if (this.rooms == null){
			this.rooms = new ArrayList<HospitalRoom>();
		 }
		 this.rooms.add(room);
		 
		 if (room.isEquipd()){
			 AddEquipment(room.getEquipment());
		 }
		}
	}
	
	void AddEquipment(HospitalEquipment equipment){
		if (this.equipments == null){
			this.equipments = new ArrayList<HospitalEquipment>();
		 }
		 this.equipments.add(equipment);
	}
}
