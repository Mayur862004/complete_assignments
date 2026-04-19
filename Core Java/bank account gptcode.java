class BankAccount
{
	int accNo;
	String name;
	double balance;
	static double interestRate;   // static variable

	// 🔹 Default Constructor (without parameter)
	BankAccount()
	{
		accNo = 0;
		name = "Unknown";
		balance = 0;
		interestRate = 0;
	}

	// 🔹 Parameterized Constructor
	BankAccount(int a, String n, double b, double i)
	{
		accNo = a;
		name = n;
		balance = b;
		interestRate = i;
	}

	// Setters
	void setAccNo(int a)
	{
		accNo = a;
	}

	void setName(String n)
	{
		name = n;
	}

	void setBalance(double b)
	{
		balance = b;
	}

	void setInterestRate(double i)
	{
		interestRate = i;
	}

	// Getters
	int getAccNo()
	{
		return accNo;
	}

	String getName()
	{
		return name;
	}

	double getBalance()
	{
		return balance;
	}

	double getInterestRate()
	{
		return interestRate;
	}

	// Display
	void display()
	{
		System.out.println(accNo+" "+name+" "+balance+" "+interestRate);
	}
}

class TestBank
{
	public static void main(String[] args)
	{
		BankAccount arr[] = new BankAccount[3];

		arr[0] = new BankAccount();   // default constructor
		arr[1] = new BankAccount(8744,"Amit",5700,12.5);
		arr[2] = new BankAccount(7,"Gabber",1,100000);

		for(int i=0;i<3;i++)
		{
			arr[i].display();
		}
	}
}