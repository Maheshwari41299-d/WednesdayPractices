package Program_Practies;

public class Patterns 
{
    public static void main(String[] args) 
	{
		int n=5;
		int count=1;
		for(int j=1;j<=n;j++)
		{
			for(int i=1;i<=n;i++)
			{
				if(count<10)
					System.out.print(" "+count++ +" ");
				else
					System.out.print(count++ +" ");
			}
			System.out.println();	
		}

	}

}
