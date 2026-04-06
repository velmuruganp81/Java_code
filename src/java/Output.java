package java;

public class Output {

	public static void main(String[] args) {
		Sbibank sbi = new Sbibank();
		Axisbank Axis = new Axisbank();
				
		  sbi.showdetails(); 
		sbi.Accountholdername("Velmurugan");
		sbi.Accountnumber(123456);
		sbi.deposit(5000);
		sbi.withdraw(4000);
      sbi.totalbalance();
      sbi.Studentname();
      
      Axis.Accountholdername("suresh");
	}

}
