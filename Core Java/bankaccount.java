import java.util.Scanner;		//scanner used for take input from users6,11,25

class BankAccount{
	int accNumber;
	String accHolderName;
	double currBalance;
	double interestRate;
	
	BankAccount(){
		accNumber = 0;
		accHolderName = "";
		currBalance = 0.0;
		interestRate = 0.0;
	}	//Default construstor
	BankAccount(int a, String h, double c, double i){
		accNumber = a;
		accHolderName = h;
		currBalance = c;
		interestRate = i;
	}	//parameterized construstor
	
	void setAccNumber(int a){
		accNumber = a;
	}
	
	void setAccHolderName(String h){
		accHolderName = h;
	}
	
	void setCurrBalance(double c){
		currBalance = c;
	}
	
	void setInterestRate(double i){
		interestRate = i;
	}		// setters
	
	int getAccNumber(){
		return accNumber;
	}
	
	String getAccHolderName(){
		return accHolderName;
	}
	
	double getCurrBalance(){
		return currBalance;
	}
	
	double getInterestRate(){
		return interestRate;
	}		//getters
	
	void display() {
		System.out.println("\n Account Number: " + accNumber);
		System.out.println("Account Holder Name: " + accHolderName);
		System.out.println("Current Balance: " + currBalance);
		System.out.println("Interest Rate: " + interestRate);
	}
}		//BankAcc code end here
/*Abhi tu likh raha hai:
void setAccNumber(int a){
	accNumber = a;
}
👉 Better version:
void setAccNumber(int accNumber){
	this.accNumber = accNumber;
}*/
class Test{
	public static void main(String[] args){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter accNumber");
		int accNum = sc.nextInt();
		
		System.out.println("Enter Name");
		String Name = sc.next();	//full name ke liye sc.nextLine
		
		System.out.println("Enter Current Balance");
		double cBalance = sc.nextDouble();
		
		System.out.println("Enter interest rate");
		double iRate = sc.nextDouble();
		
		BankAccount b1 = new BankAccount(accNum, Name, cBalance, iRate);
		b1.display();
		BankAccount b2 = new BankAccount();
		b2.display();
		/*BankAccount b1 = new BankAccount(101, "Harsh", 5000.0, 5.5);
		BankAccount b2 = new BankAccount();
		b1.display();
		b2.display();*/
	}
	
}