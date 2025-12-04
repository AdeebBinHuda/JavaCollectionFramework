package LearnMap;

import java.util.HashMap;
import java.util.Map;

public class LeMap {
     public static void main(String[] args) {
    	 
    	 //in HashMap key values comes randomly
		Map<String,Integer>number=new HashMap<>();
	   
		number.put("One",1);
		number.put("two",2);
		number.put("three",3);
		number.put("four",4);
		number.put("five",5);
		//containkey if key is not there
	//	if(!number.containsKey("five")) {
	//	number.put("five",23);
	//	}
		//or use putIfAbsent
	//	number.putIfAbsent("five",23);
		
		System.out.println(number);
		
		System.out.println(number.containsValue(3));
		
		for(Map.Entry<String,Integer> e:number.entrySet()) {
			System.out.println(e);
			
			//System.out.println(e.getKey());
			System.out.println(e.getValue());
			//System.out.println(e.toString());
		}
		
		for(String key:number.keySet()) {  //for the key value
			System.out.println(key);
		}
		
		for(Integer value:number.values()) {
			System.out.println(value);
		}
		
     }
}
