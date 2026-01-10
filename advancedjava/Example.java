package advancedjava;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
public class Example {
	public static void main(String[] args)
	{
	HashMap<Character,Integer> hm = new HashMap<>();
	hm.put('a',97);
	hm.put('b', 98);
	PriorityQueue<Map.Entry<Character, Integer>> pq = new PriorityQueue<>
	((a,b) ->
	{
		if(!a.getValue().equals(b.getValue()))
		{
			return b.getValue()-a.getValue();
		}
		return a.getValue()-b.getValue();
	});
	pq.addAll(hm.entrySet());
	String st="";
	while(!hm.isEmpty())
	{
		Map.Entry<Character, Integer> res=pq.poll();
		st=st.concat(String.valueOf(res.getKey()).repeat(res.getValue()));
		
	}
	System.out.println(st);
	}
}
