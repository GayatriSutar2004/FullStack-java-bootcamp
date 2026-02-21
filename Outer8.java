class Outer8{
	static class Inner1{
		static void add(int a){
			System.out.println(a++);
			
		}
	}
	
	public static void main(String [] args){
		Outer8.Inner1.add(1);
	}
}