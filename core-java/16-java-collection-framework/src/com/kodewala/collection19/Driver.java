package com.kodewala.collection19;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Driver {
	public static void main(String[] args) // will be executed by main thread
	{
		Map<String, Integer> productPriceMap = new HashMap<>();
//		200 threads are reading + Trs1 is trying to update price
//		20k products(Customer & reseller)
		productPriceMap.put("IPHone18", new Integer(180000));
		productPriceMap.put("Samsung Galaxy S26", new Integer(125000));
		productPriceMap.put("MacBook Pro M4", new Integer(199900));
		productPriceMap.put("Sony WH-1000XM6", new Integer(29990));
		productPriceMap.put("iPad Air", new Integer(59900));
		productPriceMap.put("OnePlus 13", new Integer(69999));
		productPriceMap.put("Dell XPS 15", new Integer(165000));
		productPriceMap.put("Apple Watch Ultra 3", new Integer(89900));
		
//		reading -> Customer thread (Tc1)
//		writing -> reseller -> put(productKey, newPrice)
		
		Map<String, Integer> productPriceMapSync = Collections.synchronizedMap(productPriceMap);
		productPriceMapSync.put("IPHone18", new Integer(185000)); // updating the price
		
	}
}
