package Logicalprograms;

public class Parameter 
{
	static int num(int n)
	{
		int count=0;
		while(n!=0)
		{
			count++;
			n=n/10;
		}
		return count;
			
	}
	public static void main(String[] args) 
	{
		int no= num(1895);
		System.out.println(no);
	}
		
}


