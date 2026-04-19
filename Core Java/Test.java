class Date		// ek user defined class, In this store info. of Date
{
	int day, month, year;		//instance variable(data members)
	String week;		// means each date Obj.. ke pass ye values hongi

	Date()			//Default constructor
	{
		day = 1;
		month = 1;
		year = 2000;
		week = "Monday";
	}

	Date(int d,int m,int y,String w)		//parameterized constructor
	{
		day = d;
		month = m;
		year = y;
		week = w;
	}
	void display()
	{
		System.out.println(day + " " + month + " " + year + " " + week);
	}
}
class Test		//syso and string ka s capital compulsary
{
	public static void main(String[] args)
	{
		Date arr[] = new Date[3]; 		// only  create 3 references of array, no create Obj.
		
		arr[0] = new Date();						//new Date() ye Obj. hai arr[0,1,2] ye sb ek reference variable hai bs
		arr[1] = new Date(7,11,2025,"Friday");
		arr[2] = new Date();				// ye comment krne pe exception error ayega.
		int i;
		for(i=0;i<3;i++){					//i<arr.length;
			System.out.println(arr[i]);
			//arr[i].display();
		}
	}
}