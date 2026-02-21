/*
	
*/

class ex15{
	
	static void div(int a,int b){
		
		System.out.println(a/b);
		
	}
	
	public static void main(String [] ar){
		int a=0;
		int b=0;
		
		try{
		String s1=ar[0];
		String s2=ar[1];
		System.out.println(s1+s2);
		
		a=Integer.parseInt(s1);
		b=Integer.parseInt(s2);
		System.out.println(a+b);
		
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Please enter only 2 values "+e);
		}
		catch(ArithmeticException e1){
			System.out.println("Please enter only numbered values "+e1);
		}
		finally{
			System.out.println("Finally reached");
		}
				
		div(a,b);


	}
}