/*
There are virtual threads are in jdk 19 & 21
When we run a java code with a main method jminimum two threads will be started 
	1. main thread to execute the code it will start from main method but if we have static {} block it will start from the first static block
		,as we may have more than one unnamed static blocks in a java code
	2.Low priority threads will be created for garbage collection
	
	to code thread we have only two options
		1.extending thread not a good practice
		2.Using the executor framework
		3.implementing Runnable interface -good practice
		4.lambda thread
		5.virtual threads from jdk 21(more light weight)
*/


class Thread17 extends Thread{
	public void run(){
		System.out.println("In run :"+Thread.currentThread().getName()+"hi");
		System.out.println(Thread.currentThread().getPriority());
	}
	
	public static void main(String [] args){
		System.out.println("In main :"+Thread.currentThread().getName());
		System.out.println(Thread.currentThread().getPriority());
		Thread17 t1=new Thread17();			//birth
		Thread17 t2=new Thread17();
		
		t1.start();	//ready to run
		t2.start();
	}
}