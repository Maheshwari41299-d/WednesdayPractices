package Logicalprograms;

public class SumofFactorial 
{
		static int facts(int n)
		{
			int fact=1;
			for(int i=n; i>=1;i--)
			{
				fact = fact*i;
			}
			return fact;
		}

		public static void main(String[] args) 
		{
			int n=135;
			int sum=0;
			while(n!=0)
			{
				int rem=n%10;
				sum=sum+facts(rem);
				n=n/10;
			}
			System.out.println(sum);
		}
}
			
