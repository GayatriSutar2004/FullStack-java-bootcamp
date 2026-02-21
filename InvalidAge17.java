/*

public class InvalidAge17 extends Exception{

	String ex=null;
	InvalidAge17(String myex){
		this.ex=myex;
		System.out.println("Invalid Age Exception  called "+this.ex);
	}
	
	public String toString(){
		return "This is the instance of invalideAgeExceotion"+this.ex;
	}
}*/

class TestAge18{
	
	public static void main(String [] args){
		String age=ar[0];
		int tage=Integer.parseInt(age);
		
		try{
			if(tage<18){
				throw new InvalidAge17(age);
			}
		}catch (InvalidAge17 e){
			System.out.println(e);
		}
	}
}