package com.kodewala.collection20;

public class Driver1 {
	public static void main(String[] args) throws InterruptedException {
//		creting Counter object
		Counter counter = new Counter();
//		creating Runnable object
		Runnable r1 = () -> {
			for (int i = 0; i < 10000; i++) {
				counter.count();
			}
		};
//		passing the runnable object in argument
		Thread t1 = new Thread(r1);
//		creating another Runnable object and passing in Thread...
		Runnable r2 = () -> {
			for (int i = 0; i < 10000; i++) {
				counter.count();
			}
		};
		
		Thread t2 = new Thread(r2);
		
		t1.start();
		t2.start();
		
		Thread.sleep(2000);
		
		System.out.println(counter.count);

	}
}

class Counter {
	int count = 0;
	void count() {
		count++;
	}
}
