package com.mutithreading;


class ResourceQueue{
	
	 int i=0;
	 boolean status=false;

	synchronized void put(int i) throws InterruptedException {
		while(status) {
			wait();
		}
		this.i=i;
		System.out.println("PUT : " +i);
		status=true;
		notify();
		
	}
	
	synchronized void get() throws InterruptedException {
		
		while(!status) {
			wait();
		}
		System.out.println("GET : " +i);
		status=false;
		notify();
		
	}
	
}

class Producer3 implements Runnable{
	ResourceQueue rq;
	public Producer3(ResourceQueue rq) {
	 this.rq=rq;
	 Thread t=new Thread(this,"Producer3");
	 t.start();
	}

	@Override
	public void run() {
		int i=0;
		while(true) {
			
			try {
				rq.put(i++);
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		
	}
	
}

class Consumer3 implements Runnable{
	ResourceQueue rq;
	public Consumer3(ResourceQueue rq) {
		this.rq=rq;
		Thread t1=new Thread(this,"consumer3");
		t1.start();
	}

	@Override
	public void run() {
		
		while(true) {
			try {
				
				Thread.sleep(1000);
				rq.get();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
		}
		
	}
	
}







public class InterThreadCommunication3 {

	public static void main(String[] args) {
		
		System.out.println("main method started");
		ResourceQueue r= new ResourceQueue();
		Producer3 p= new Producer3(r);
		Consumer3 c= new Consumer3(r);
		
		

	}

}
