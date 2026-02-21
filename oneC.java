/*

		there can be multiple classes in a file having main method to run the rule is just to give teh name to the one being called to the file 
		to call the main from oneC i will have className.methodName(arguments);
*/


class oneC{
	public static void main(String ars[]){
		System.out.println("hi");
	}
}

class Two{
	public static void main(String ars[]){
		System.out.println("hi");
		oneC.main(new String[]{});
	}
}