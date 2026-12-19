package Model;

import java.io.Serializable;

public class HospitalFinancial_Accounts implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String ID;
	private String AccountName;
	private double Balance;
	
	HospitalFinancial_Accounts(){
		
	}
	
	HospitalFinancial_Accounts(String ID, String AccountName){
		this.ID = ID;
		this.AccountName = AccountName;
	}
	
	HospitalFinancial_Accounts(String ID, String AccountName, double Balance){
		this.ID = ID;
		this.AccountName = AccountName;
		this.Balance = Balance;
	}
	
	public void ToString(){
		System.out.println("ID: " + ID + ", AccountName: " + AccountName + ", Balance: " + Balance);
	}
	
	public String getID() {
		return ID;
	}
	
	public void setID(String ID) {
		this.ID = ID;
	}
	
	public String getAccountName() {
		return AccountName;
	}
	
	public void setAccountName(String accountName) {
		AccountName = accountName;
	}
	
	public double getBalance() {
		return Balance;
	}
	
	public void setBalance(double balance) {
		Balance = balance;
	}

	public void addCharge(double calculculateCost) {
		this.Balance += calculculateCost;
		
	}
	

}
