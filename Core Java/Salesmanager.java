class Salesmanager{
	int id;
	String name;
	double salary;
	double incentive;
	
	Salesmanager(int i, String n, double s, double inc){
		id = i;
		name = n;
		salary = s;
		incentive = inc;
	}
	
	void display(){
		System.out.println(id+" "+name+" "+salary+" "+incentive);
	}
	
	public static void main(String[] args){
		Salesmanager arr[] = new Salesmanager[2];
		
		arr[0] = new Salesmanager(101,"Prince",90000,35000);
		arr[1] = new Salesmanager(102,"Harsh",95000,25000);
		
		int i;
		for(i=0;i<2;i++){
			arr[i].display();
		}
	}
}