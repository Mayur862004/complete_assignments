class HR{
	int id;
	String name;
	double salary;
	double commission;
	
	HR(int i, String n, double s, double c){
		id = i;
		name=n;
		salary=s;
		commission=c;
	}
	
	void display(){
		System.out.println(id+" "+name+" "+salary+" "+commission);
	}
	
	public static void main(String[] args){
		HR arr[]=new HR[2];
		
		arr[0]=new HR(001,"Kashish",45000,2000);
		arr[1]=new HR(002,"Karish",55000,5000);
		
		int i;
		for(i=0;i<2;i++){
			arr[i].display();
		}
	
	}
}