package advancedjava;
import java.util.HashMap;
import java.util.Map;
public class Roman {
	    public static void main(String[] args) 
	    {
	    	int sum=0;
	     HashMap<Character,Integer> hm = new HashMap<>();
	     String st ="MCMXCIV"; 
	     hm.put('I',1);
	     hm.put('V',5);
	     hm.put('X',10);
	     hm.put('L',50);
	     hm.put('C',100);
	     hm.put('D',500);
	     hm.put('M',1000);
	     for(char ch:st.toCharArray())
	     {
	    	  sum += hm.get(ch);   
	        }

	        System.out.println(sum);
	    }
	}
	    