package advancedjava;

class Check {

	 public static  int uniquePaths(int m, int n,int i,int j)
{
        if(i==m-1 && j==n-1)
        {
        return 1;
        }
        if(i>=m || j>=n)
        {
            return 0;
        }
        return uniquePaths(m,n,i+i,j)+uniquePaths(m,n,i,j+1);
}
	 public static void main(String[] args)
         {
		 int m=3,n=2;
         System.out.println(uniquePaths(m,n,0,0));
         }
    }
