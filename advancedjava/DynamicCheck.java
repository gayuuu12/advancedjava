package advancedjava;
import java.util.Scanner;
public class DynamicCheck {
	public static void main(String[] args)
	{
		Scanner sc = new  Scanner(System.in);
		int m =sc.nextInt();
		int n =sc.nextInt();	
		int[][]  arr = new int[m][n];
		for(int i=0;i<arr[0].length;i++)
		{
			arr[0][i]=1;
		}
			for(int j=0;j<arr.length;j++)
			{
				arr[j][0]=1;
		}
		for(int i=1;i<arr.length;i++)
		{
			for(int j=1;j<arr[0].length;j++)
			{
				arr[i][j]+=arr[i-1][j]+arr[i][j-1];
				
			}
		}
	System.out.println(arr[m-1][n-1]);
	}
}
