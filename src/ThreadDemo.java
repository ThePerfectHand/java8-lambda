
public class ThreadDemo {
	public static void main(String[] args) {
		
		//First Thread : Thread name  - HeY
		
		//without creating runnable impl /anonymous class, directly calling by lambda by implementing Runnable
		
		
		Runnable thread1 = ()->{
			
			//this is the body of thread
			
			for(int i= 1; i<=10; i++) {
			System.out.println("print the number "+ i);
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			} 
			
		};
		Thread t  = new Thread(thread1);
		t.setName("HeY");
		t.start();
		
		
		Runnable t2 = ()->{
			 for(int i=1; i<=10; i++) {
				 System.out.println("two ka table:" +i*2);
				 
				 
				 try {
				 Thread.sleep(2000);
				 }
				 catch(InterruptedException e) {
					 e.printStackTrace();
				 }
			 }
			
			
		};
		Thread t22 = new Thread(t2);
		t.setName("HY");
		t22.start();
		
		
	}

}
