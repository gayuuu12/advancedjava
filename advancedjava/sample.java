package advancedjava;

import java.util.TreeMap;

import java.util.Map;

import java.util.Collections;

public class sample {

	void freq(String st,TreeMap<Character,Integer> mp) {

		for(char c:st.toCharArray()) {

			mp.put(c, mp.getOrDefault(c, 0)+1);

		}

	}

	String reArrange(TreeMap<Character,Integer> mp) {

		StringBuilder sb = new StringBuilder();

		while (!mp.isEmpty()) {

		    int maxFreq = Collections.max(mp.values());

		    char maxChar = 0;

		    for (Map.Entry<Character, Integer> e : mp.entrySet()) {

		        if (e.getValue() == maxFreq) {

		            maxChar = e.getKey();

		            break;

		        }

		    }

		    sb.append(String.valueOf(maxChar).repeat(maxFreq));

		    mp.remove(maxChar);

		}

		return sb.toString();

	}
	public static void main(String[] args) {
		String st="engineering";
		TreeMap<Character,Integer> mp=new TreeMap<>();
		sample s=new sample();
		s.freq(st, mp);
		String res=s.reArrange(mp);
		System.out.println(res);
	}
}
































