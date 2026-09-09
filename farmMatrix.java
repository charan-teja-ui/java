import java.util.Arrays;
class  multiarray2
{
	public static void main(String[] args) 
	{
		int res=Integer.MAX_VALUE;
		int arr[][]=new int[][]{{33,2,2,4},{1,2,2,4},{1,2,2,4},{1,2,2,4}};
		for(int i=0;i<arr.length ;i++)
		{
			
			int a=i,b=0;
			int sum=0;
			for(int j=0;j<arr[i].length ;j++)
				
			
			{
	
				while(a>=0){
					sum+=arr[a][b];
					a--;
					b++;
				}
			
			}
		
			if (sum<res)
			{
				res=sum;
			}
		
		}
		
		for(int i=arr.length-1;i>0 ;i--)
		{
			int a=i;
			int sum=0;
			for(int j=1;j<=arr.length-1;j++)
		   {
				
	        int b=j;
			while(a>=0){
				sum+=arr[a][b];
				a--;
	
			}
			
		}
		
       if (sum<res)
		{
			res=sum;
			
		}
		
	}
	System.out.println(res);
	
	
}
}