 /*
	we dont need a class to implement the interface no implements interface required.
	interface implementation done like an expression
	thats why we call it a lambda expression
	arg type also not required 
	no braces required  if its a single stmt
	@FunctionalInterface annotation is required to check at compile time 
	whether the interface is eligivle for Lambda as the rule says only one abstract method must be there .
	default and final methods can be therer with full body since jdk 8
 */
 
 interface LambadaCal10{
	void result(int a,int b);
}

//tradional way of implementing an interface
class UseLambadaCal10 implements LambadaCal10{
	public void result(int a,int b){
		System.out.println(a+b);
	}
	
	public static void main(String [] args){
		UseLambadaCal10 C=new UseLambadaCal10();
		C.result(12,23);
	}
}