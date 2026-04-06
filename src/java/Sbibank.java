package java;

public class Sbibank extends Bankdetails implements Demo {
	
	double balance = 20000.00;

	@Override
	void Accountholdername(String name) {
		System.out.println("Account holder name is :"+name);
		
	}

	@Override
	void Accountnumber(int no) {
		System.out.println("Account numer is :"+no);
	}

	@Override
	void deposit(double amount) {
		System.out.println("Deposit amount:"+amount);
		
		balance = balance+amount;
		
	}

	@Override
	void withdraw(double amount) {
		System.out.println("Withdraw amount:"+ amount);
		balance = balance-amount;
	}

	@Override
	void totalbalance() {
		System.out.println("total Balance"+ balance);
		
	}

	@Override
	public void Studentname() {
		System.out.println("manimozhiyan");
		
	}

}
