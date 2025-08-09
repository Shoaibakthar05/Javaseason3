package map;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo2 {

	public static void main(String[] args) {
		
		Map<String, String> hMap= 	new HashMap<String, String>();
		
		System.out.println(hMap.size());   //0
		
		hMap.put("Manager","Shoaib");
		
		hMap.put("Test Lead", "Muzeem");
		
		hMap.put("Developer", "Moien");
		
		hMap.put("Product Owner", "Jana");
		
		System.out.println(hMap.size());
		
		System.out.println(hMap);
		
	}

}
