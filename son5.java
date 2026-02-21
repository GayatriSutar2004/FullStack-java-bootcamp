/*
	Access modifiers
			1.public
			2.Private
			3.protected
			
			
	~reason for getting ans 17 age for this Father f=new son();
	
	Only methods can be overritten not the arrtibutes 
	as call to overriden method is given at the runtime(JVM) not compile time
	which method to call decided at the runtime 
	
	~Robust technology 
	
			
*/

class Father{
	int age=50;
	
	void job(){
		System.out.println("tech trainer");
	}
	
	void property(){
		System.out.println("A house in native");
	}
	
	void hobby(){
		System.out.println("I like singging and drawing");
	}
}

class son5 extends Father{

	int age=17;
	public static void main(String aras[]){
		Father f=new Father();
		f.job();
		f.property();
		f.hobby();
		
		son5 s=new son5();
		s.job();
		s.property();
		s.hobby();
		
		Father f2=new son5()
		System.out.println(f2.age);
		
	}
}