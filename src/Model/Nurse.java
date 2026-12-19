package Model;

public class Nurse extends HospitalStaff{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String ID;
	private String Name;
	private double Salary;
	private boolean OnDuty;
	
	Nurse(){
		
	}
	
	Nurse(String ID, String Name){
		this.Name = Name;
		this.ID = ID;
	}
	
	Nurse(String Name, String ID, double Salary, boolean OnDuty){
		this.Name = Name;
		this.ID = ID;
		this.Salary = Salary;
		this.OnDuty = OnDuty;
	}
	
	public String toString(){
		return ("Name: " + Name + ", ID: " + ID + ", Salary: " + Salary + ", OnDuty: " + OnDuty);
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
	
	public double getSalary() {
		return Salary;
	}  
	
	public void setSalary(double salary) {
		Salary = salary;
	}
	
	public void Work() {
		if (OnDuty) {
			System.out.println("Nurse " + Name + " is working");
		} else {
			System.out.println("Nurse " + Name + " is currently off duty.");
		}
	}


}
