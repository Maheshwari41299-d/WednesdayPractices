package Logicalprograms;

public class Remo 
{
	static void num(int n)
	{
		int count=0;
		while(n!=0)
		{
			count++;
			n=n/10;
		}
		System.out.println(count);	
	}
	public static void main(String[] args) 
	{
		num(1896);
	}
		
}


