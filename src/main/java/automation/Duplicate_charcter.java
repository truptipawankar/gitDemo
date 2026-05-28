package automation;

import java.util.HashMap;
import java.util.Map;

public class Duplicate_charcter {
	
	public void FLOW2()
	{
		System.out.println("BE MY BAE");
	}
	 public static void CounterUniquecharacter(String str) {
	        Map<Character, Integer> map = new HashMap<Character, Integer>();
	        char[] charArray = str.toCharArray();

	        for (char c : charArray) {
	            if (map.containsKey(c)) {
	                map.put(c, map.get(c) + 1);
	            } else {
	                map.put(c, 1);
	            }
	        }

	        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
	            if (entry.getValue() > 1) {
	                System.out.println(entry.getKey() + " : " + entry.getValue());
	            }
	        }
	 }
    public static void CounterDuplicatecharacter(String str) {
        Map<Character, Integer> map = new HashMap<Character, Integer>();
        char[] charArray = str.toCharArray();

        for (char c : charArray) {
            if (map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            } else {
                map.put(c, 1);
            }
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
    }

    public static void main(String[] args) {
        String str = "college";
        
        CounterDuplicatecharacter(str);
    }
}
