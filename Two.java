/*
	class Two{
	 static void add(int a,int b)
	{
		
	System.out.println(a+b);
	}
	
	public static void main(String [] args){
		add(13,24);
	}
}
	
*/

/**
This is the sample document this will create html file in the same folder u can see
			and to generate this file first run javadoc filename.java then open the folder
			and another thing to make sure doing this is to make the class as public

		*POST- Used for sending data to teh server though in some cases it can be used to fetch also		
		*Stateless adn stateful protocol 
*/

public class Two{
	
	 
	 static int add(int a,int b)
	{
		
	System.out.println(a+b);
	return a+b;
	}
	
	
	public static void main(String [] args){
		System.out.println(add(13,24));
	}
}
	