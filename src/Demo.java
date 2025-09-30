

public class Demo {
	public static void main(String[] args) {
		
		
		System.out.println("Stated");
		
		//1.BY USING TRADITION WAY TO IMPLEMENTATION OF FUNCTIONAL INTERFACE
		//MyInterfaceImpl myInterface = new MyInterfaceImpl();// we can create obj for Impl class
		/*
		 * MyInterface myInterface = new MyInterfaceImpl();// or we can keep parent
		 * myInterface.run();
		 */
		
		/*
		 * //2.BY USING ANONYMOUS CLASSES MyInterface i = new MyInterface() {
		 * 
		 * @Override public void run() { // TODO Auto-generated method stub System.out.
		 * println("This the annonymous class... MyIntrface ka child class hai"); } };
		 * 
		 * i.run();
		 * 
		 * MyInterface i2 = new MyInterface() {
		 * 
		 * @Override public void run() { // TODO Auto-generated method stub
		 * System.out.println("2nd annonymous class.. "); } }; i2.run();
		 * 
		 */	
		
		
		//3.BY USING LAMBDA EXPRESSION
		
	MyInterface i = () -> {  //can remove braces if only line is there.
		System.out.println("This is the Lambda Expression intead of lot of anonymous class code.");
		};
		
	i.run();
	
	MyInterface i2 =()->{
		System.out.println("THis the 2nd times");
	};
	i2.run();	
	
	
	//Calling/using SumInterface by lambda
	
	SumInterface s = (int a, int b)->{ return a+b; }; //(a,b)->a+b; is also right
	
	System.out.println(s.sum(10, 20));
	System.out.println(s.sum(1, 20));
	
	
	//Calling/using LengthInterface by lambda 
	
	LengthInterface lengthInterface = str -> str.length();
	
	System.out.println("total is "+lengthInterface.getLength("Aqwrtyuiwrtyuiortfgyhuji"));
	
	}
	}


