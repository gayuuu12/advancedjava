package advancedjava;
import java.util.HashMap;
public class Romantoint {
	    public static void main(String[] args) {
	        HashMap<Character, Integer> hm = new HashMap<>();
	        String s="IVXVM";
	        hm.put('I', 1);
	        hm.put('V', 5);
	        hm.put('X', 10);
	        hm.put('L', 50);
	        hm.put('C', 100);
	        hm.put('D', 500);
	        hm.put('M', 1000);

	        int sum = 0;

	        for (int i = 0; i < s.length(); i++) {
	            int curr = hm.get(s.charAt(i));

	            if (i + 1 < s.length() && curr < hm.get(s.charAt(i + 1))) {
	                sum -= curr;   
	            } else {
	                sum += curr;   
	            }
	        }
	        System.out.println(sum);
	    }
	}
