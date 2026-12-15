package com.kodewala.collection17;

import java.util.Iterator;

public class Driver6 {
	public static void main(String[] args) {
		String[] names = {"Aditya", "Ram", "Shyam", "Biduyut", "Akshay"};
		NameContainer container = new NameContainer(names);
		Iterator<String> itr = container.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}

class NameContainer implements Iterable<String> {
	private String[] names;
	private int size;
	
	public NameContainer(String[] names) {
		this.names = names;
		this.size = this.names.length;
	}
	
	@Override
	public Iterator<String> iterator() {
		return new NameContainerIterator();
	}
	
	private class NameContainerIterator implements Iterator<String> {
		private int pos = 0;
		@Override
		public boolean hasNext() {
			return pos < size;
		}
		
		@Override
		public String next() {
			return names[pos++];
		}
	}
}
