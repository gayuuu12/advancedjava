package advancedjava;
import java.util.*;
public class Program 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		String st = sc.nextLine();
		boolean[] count=new boolean[26];
		st.toLowerCase();
		for(int i=0;i<st.length();i++)
		{
			char ch=st.charAt(i);
			if(ch >='a' && ch <='z')
			{
				count[ch - 'a'] = true;
			}
		}
		for(boolean value : count)
		{
			if(!value)
			{
				System.out.println("not a panagram");
			return;
			}
			else
			{
				System.out.println("a panagram");
				return;
			}
		}				
				
		}
}
