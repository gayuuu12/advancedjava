package advancedjava;

import java.util.Arrays;

public class BubbleSort {
public static void main(String[] args)
{
	 int[] a = {4,2,5,1,3};
	 for(int j=0;j<a.length;j++)
	 {
	 for(int i =0;i<a.length-1;i++)
	 {
		 if(a[i+1]<a[i])
		 {
			 int swap=a[i];
			 a[i]=a[i+1];
			 a[i+1]=swap;
		 }
	 }
	 }
	 System.out.println(Arrays.toString(a));
		
	 }
}

