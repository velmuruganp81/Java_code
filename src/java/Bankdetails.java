package java;

public abstract class Bankdetails {
	
	abstract void Accountholdername(String name);
	abstract void Accountnumber(int no);
	abstract void deposit(double amount);
	abstract void withdraw(double amount);
	abstract void totalbalance();

	void showdetails() {
		System.out.println("Welcome to sbi bank");
	}
}
