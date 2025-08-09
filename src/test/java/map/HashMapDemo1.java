package map;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo1 {

	public static void main(String[] args) {
		
		Map<Integer, String> hMap= 	new HashMap<Integer, String>();
		
		System.out.println(hMap.size());   //0
		
		hMap.put(100,"Shoaib");
		
		hMap.put(101, "Muzeem");
		
		hMap.put(102, "Moien");
		
		hMap.put(103, "Jana");
		
		System.out.println(hMap.size());
		
		System.out.println(hMap);
		
	}

}
