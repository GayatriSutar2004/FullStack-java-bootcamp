/*
	class- public default(no modifier  - package friendly)
	Nested class- public protected default private static 
	Variable & Method -public protected default private 
	
*/

class Outer7{
	int x=1;
	
	
	void callInner(){
		Inner n=new Inner();
		n.add(30);
	}
	
	
	private class Inner{
		int y=10;
		void add(int a){
			a++;
			System.out.println(a);
		}
	}
	
	
	public static void main(String []args){
		Outer7 o=new Outer7();
		o.callInner();
	}
}