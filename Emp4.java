/*

		if arg constructor is created u cant call a default constructor created by the sys it will throw the error
*/


class Emp4{


	int id;
	String nm;
	int sal;
	static int count;
	
	Emp4(int eid,String enm,int esal){
		System.out.println("Emp obj created using 3 arg passing to constructor");
		this.id=eid;
		this.nm=enm;
		this.sal=esal;
		count++;
		System.out.println(count);
	} 
	
	public static void main(String []args){
		Emp4 e=new Emp4(1,"asdf",100000);
		
		System.out.println(e.id);
		System.out.println(e.nm);
		System.out.println(e.sal);
		
		Emp4 e2=new Emp4(2,"a2sdf",1000000);
		
		System.out.println(e2.id);
		System.out.println(e2.nm);
		System.out.println(e2.sal);
		

	}
}