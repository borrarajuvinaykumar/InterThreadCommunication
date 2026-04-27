package com.producerconsumer;






class TestResource{
	int i=0;
	boolean status=false;
synchronized	void put(int i) throws InterruptedException {
		while(status) {
			wait();// while we using wait it gives java.lang.IllegalMonitorStateException so we give synchronized.
		}
		this.i=i;
		System.out.println("put:"+i);
		status=true;
		notify();
	}
	synchronized void get() throws InterruptedException {
		while(!status) {
			wait();
		}
		System.out.println("get:"+i);
		status=false;
		notify();
	}
}
class producer extends Thread {
	TestResource r1;
	producer(TestResource r1) {
		this.r1=r1;
//		Thread t1=new Thread(this,"producer");
//		t1.start();
	}
	@Override
	public void run() {
		int i=0;
		while(true) {
			try {
				r1.put(i++);
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}


	}

}
class consumer extends Thread{
	TestResource r1;
	consumer(TestResource r1) {
		this.r1=r1;

//		Thread t2=new Thread(this,"consumer");
//		t2.start();
	}
	@Override
	public void run() {
		while(true) {
			try {
				r1.get();
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}


	}

}


public class InterThreadCommunication {

	public static void main(String[] args) {
		System.out.println("main method started:");
		TestResource r1 =new TestResource();
		consumer c=new consumer(r1);
		c.start();
		producer p=new producer(r1);
		p.start();
		System.out.println("main method ended");
	}

}
