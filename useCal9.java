/*
	passing object as parameter to the method

*/

class calculator9{
	void add(int a){
		a++;
		System.out.println(a);
	}
}

class useCal9{
	void result(calculator9 c){
		c.add(2);
	}
	
	public static void main(String [] args){
	  useCal9 U=new useCal9();
	  calculator9 c=new calculator9();
	  U.result(c);
	}
}