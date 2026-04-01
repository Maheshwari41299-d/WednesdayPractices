package Program_Practies;

public class Alphabets_Pattern 
{

	public static void main(String[] args) 
	{
		int n=5;
		char count='A';
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
			   System.out.print(count++ +" ");
			}
			System.out.println();
		}     
	}


}
