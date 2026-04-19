class Admin
{
	int id;
	String name;
	double salary;
	double allowance;

	Admin(int i,String n,double s,double a)
	{
		id=i;
		name=n;
		salary=s;
		allowance=a;
	}

	void display()
	{
		System.out.println(id+" "+name+" "+salary+" "+allowance);
	}

	public static void main(String[] args)
	{
		Admin arr[] = new Admin[2];

		arr[0] = new Admin(401,"Neha",35000,3000);
		arr[1] = new Admin(402,"Pooja",37000,3500);

		for(int i=0;i<2;i++)
		{
			arr[i].display();
		}
	}
}