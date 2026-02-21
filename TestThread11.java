/*

	following 
	2 threads will be created by default -one is to run main and other for garbage collection
	main thread name is different than method main thread main is  the process whereas the method is the entrypoint
	
	two types of OS-timestamp(Linux) adn priority based(Windows)
*/

class TestThread11{
	public static void main(String [] args){
		System.out.println(Thread.currentThread().getName()); //output -main
	}
}