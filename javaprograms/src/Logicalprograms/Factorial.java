package Logicalprograms;

public class Factorial {
	static void facts(int n)
	{
		int fact=1;
		for(int i=n; i>=1;i--)
		{
			fact = fact*i;
		}
		System.out.println(fact);		
	}

	public static void main(String[] args) 
	{
		int n=135;
		while(n!=0)
		{
			int rem=n%10;
			facts(rem);
			n=n/10;
		}
		
	}

}
