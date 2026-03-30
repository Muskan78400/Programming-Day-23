package Day23;

import java.util.HashMap;

public class FrequencyOfChrcterUsingHashing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "Hello world";
		HashMap<Character, Integer> map = new HashMap<>();
		
		for(int i =0; i<s.length(); i++) {
			char c = s.charAt(i);
			
			if(map.containsKey(c)) {
				int x = map.get(c) + 1;
				map.put(c,x );
				
			}
			else {
				map.put(c, 1);
			}
		}
		//System.out.println(map);
//		 for (Character key : map.keySet()) {
//	            System.out.println(key + " -> " + map.get(key));
//	        }
//		
//		for (var entry : map.entrySet()) {
//		    System.out.println("'" + entry.getKey() + "' -> " + entry.getValue());
//		}
		
		for (Character key : map.keySet()) {
		    System.out.println("'" + key + "' -> " + map.get(key));
		}
	}
	
	

}
