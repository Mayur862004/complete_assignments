class Employee{
	int id;
	String name;
	double salary;
	
	Employee(int i, String n, double s){
		id = i;
		name = n;
		salary = s;
	}
	
	void display(){
		System.out.println(id+" "+name+" "+salary);
	}
	
	public static void main(String[] args){
		Employee arr[] = new Employee[2];
		
		arr[0] = new Employee(101,"Prince",70000);
		arr[1] = new Employee(102,"Harsh",77000);
		
		int i;
		for(i=0;i<2;i++){
			arr[i].display();
		}
	}
	
}