package advancedjava;

public class Palindrome {
public static void main(String[] args)
{
	String st = "MOM";
	String rev ="";
	for(char ch:st.toCharArray())
	{
		rev=rev+ch;
	}
	if(st.equals(rev))
	{
		System.out.println("palindrome");
	}
	else
	{
		System.out.println(" not a palindrome");
	}
}
}
