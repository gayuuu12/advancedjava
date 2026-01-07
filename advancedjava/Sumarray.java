package advancedjava;
import java.util.Scanner;
public class Sumarray 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int[ ] [ ] arr=new int[3][3];
		int sum1=0;
		int sum2=0;
		for(int j=0;j<arr.length;j++)
		{
			for(int i=0;i<arr.length;i++)
			{
				arr[i][j]=sc.nextInt();
				System.out.println(arr[i][j]);
				if(arr[i]==arr[j])
		{
			sum1+=arr[i][j];
			sum2+=arr[i][arr.length-i-1];
			System.out.println("left to right diganol: "+sum1+"  right to left diagonal: "+sum2);
		}
		}
	}
}
}
