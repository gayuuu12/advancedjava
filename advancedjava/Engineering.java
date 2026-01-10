package advancedjava;
import java.util.TreeMap;
import java.util.Map;
public class Engineering 
{
	public static void main(String[] args) {
	TreeMap<Character,Integer> tm = new TreeMap<>();
	String st="engineering";
	for(char ch : st.toCharArray())
	{
		if(tm.containsKey(ch))
		{
			tm.put(ch,tm.get(ch)+1);
		}
		else
		{
			tm.put(ch, 1);
		}
	}
	System.out.println(tm);
	while(!tm.isEmpty())
	{
		int max =0;
		char ch2= '\0';
		for(Map.Entry<Character,Integer> it:tm.entrySet())
		{
			if(it.getValue()>max)
			{
				max=it.getValue();
				ch2=it.getKey();
			}
		}
		tm.remove(ch2);
		st+=ch2;
		System.out.println(st);
	}
	}

}
