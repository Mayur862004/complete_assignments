class Date		//class ka c small bcz it is keyword
{
	void setDay(int x)
	{
		day = x;
	}
	int day, month, year;
	//string dow;
} //Date end here

class Test
{
	public static void main(String[] a)	// s always capital
	{
		Date d1;		//Refence
		//int a; ---> No need to define again already define in void main
		d1 = new Date();
		System.out.println(a);
		System.out.println(d1);		// S always capital
		d1.setDay(31);
		
	}
}
