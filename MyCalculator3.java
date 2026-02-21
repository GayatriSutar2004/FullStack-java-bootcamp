/*
	object can also be printed it returns something like MyCalculator@4517d9a3
*/

class MyCalculator {
	void add(int a,int b){
		System.out.println(a+b);
	}
	
	void Sub(int a,int b){
		System.out.println(a-b);
	}
	
	public static void main(String [] args){
		MyCalculator m=new MyCalculator();
		m.add(12,23);
		m.Sub(23,12);
		System.out.println(m);
	}
	
}