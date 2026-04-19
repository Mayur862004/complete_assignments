class BankAccount{			// used Static7,11,25
	int accNumber;
	String accHolderName;
	double currBalance;
	static double interestRate;
	
	static{
		interestRate = 10.0;
	}
	
	BankAccount(){
		accNumber = 2525;
		accHolderName = "Pandu";
		currBalance = 600;
	}	//Default construstor
	BankAccount(int a, String h, double c){
		accNumber = a;
		accHolderName = h;
		currBalance = c;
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

class Test{
	public static void main(String[] args){
		BankAccount b1 = new BankAccount(101, "Harsh", 5000.0);
		BankAccount b2 = new BankAccount();
		b1.display();
		b2.display();
		b1.display();
	}
	
}