package Logicalprograms;

public class SumofOdd_Even {

	public static void main(String[] args) 
	{
		int[] ar= {2,4,11,7,5,9,8};
		int Evensum=0;
		int oddsum=0;
		
		for(int i=0;i<ar.length;i++)
		{
			if(ar[i] %2 ==0)
			{
				Evensum =Evensum +ar[i];
			}
			else
			{
				oddsum=oddsum+ar[i];
			}
		}
			System.out.println("Sum of Even no="+Evensum);
			System.out.println("Sum of odd no="+oddsum);

	}

}
