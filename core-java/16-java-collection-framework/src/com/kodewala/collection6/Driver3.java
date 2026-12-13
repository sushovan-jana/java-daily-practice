package com.kodewala.collection6;

public class Driver3 {
	public static void main(String[] args) {
		/**
		 * Every object will have own hashCode
		 * When we want to show that objects are meaning fully same then we have 
		 * to override equals () method of object class
		 */
		Person person1 = new Person();
		System.out.println(person1.hashCode());
		
		Person person2 = new Person();
		System.out.println(person2.hashCode());


	}
}
