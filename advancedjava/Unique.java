package advancedjava;

import java.util.Scanner;

public class Unique {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int count=0;
		for(int i=0;i<25000;i++)
		{
			if(n!=0)
			{
			int digit=n%10;
			n=n/10;
			
			count++;
			if(count!=0 )
			{
				System.out.println(digit+"Unique digit");
			}
			else
			{
				System.out.println(digit+"not a Unique digit");
			}
			}
		}
	}
}
