package com.sushovan.collection.arraylist;
/*
 * Creating custom ArrayList
 */
public class Driver17 {
	Object[] a = null;
	int index = 0;
	
	public Driver17(int size) {
		a = new Object[size];
	}
	
	public Driver17() {
		a = new Object[10];
	}
	
	public void add(Object obj) {
		if (index >= a.length) {
			int newSize = a.length + (a.length / 2);
			Object[] ar = new Object[newSize];
			for (int i = 0; i < a.length; i++) {
				ar[i] = a[i];
			}
			
			a = ar;
		}
		a[index++] = obj;
		
	}
	
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("[");
		for (int i = 0; i < a.length; i++) {
			
			if (i == (a.length - 1)) {
				builder.append(a[i]);
			} else {
				if (null != a[i])
					builder.append(a[i]);
			}
			
			
			builder.append(a[i] + ", ");
		}
		builder.append("]");
		
		return builder.toString(); // builder is StringBuilder type and this method expects String to return, so converting StringBuilder to String
	}
}
