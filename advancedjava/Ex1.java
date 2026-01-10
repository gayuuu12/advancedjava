package advancedjava;

import java.util.HashMap;
import java.util.Map;

public class Ex1 {
	public static void main(String[] args) {
		HashMap<Character,Integer> hm=new HashMap<>();
		hm.put('a', 1);
		hm.put('b', 2);
		hm.put('c', 3);
		for(char ch1:hm.keySet()) {
			System.out.println(ch1);
		}
		for(Integer ch2:hm.values()) {
			System.out.println(ch2);
		}
		for(Map.Entry<Character, Integer> it:hm.entrySet()) {
			System.out.println(it);
		}
		
	}
	

}
