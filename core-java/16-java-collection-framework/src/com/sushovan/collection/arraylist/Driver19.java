package com.sushovan.collection.arraylist;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class Driver19 {
	public static void main(String[] args) throws InterruptedException {
		List<Integer> list = new Vector<>();
		list.add(1000);
		list.add(2000);
		list.add(3000);
		
		/*
		 * Two threads are allowed to perform task simultaneously on the same object
		 */
		Runnable r1 = () -> {
			System.out.println("r1 .....");
			list.add(10);
		};
		
		Runnable r2 = () -> {
			System.out.println("r2 .....");
			list.add(200);
		};
		
		Thread t1 = new Thread(r1, "thread 1");
		Thread t2 = new Thread(r2, "thread 2");
		t1.start();
		t2.start();
		/*
		 * To give time to another two threds to complete their jobs so that we can see
		 * both threads are working together on ArrayList object
		 */
//		Thread.sleep(5000);
		
		System.out.println(list);

	}
}
