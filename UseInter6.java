interface Inter2{
	void sub(int a,int b);
}

interface Inter1{
	void add(int a,int b);
}

class UseInter6 implements Inter2{
	public void sub(int a,int b){
		a--;
		System.out.println(a-b);
	}
	
	public static void main(String []args){
		Inter2 i=new UseInter6();
		i.sub(100,20);
	}
}

/*
 its an abstract class
 we use the interface keyword to write an interface 
 it can have only method definition
 all methods in an interface are public abstractwe can declare it as public abstract or just declare without 
 the implemneting class must oberride the method with public avvess equal access or more acess so we have
 no other option only -public 
 one interface can extend another interface a class implement multiple interfaces 
 eg: UI code a frame created will be using ActionListener ,MouseListener,MouseMotionListener ,WindowListener,ItemListener
*/