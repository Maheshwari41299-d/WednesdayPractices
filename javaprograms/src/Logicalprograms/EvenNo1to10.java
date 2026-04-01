package Logicalprograms;

public class EvenNo1to10 {

	public static void main(String[] args) 
	{
		int n=123456879;
		int even=0;
		while(n!=0)
		{
			int rem=n%10;
			if(rem%2==0)
			{
				even=even*10+rem;
			}
			System.out.println(even);
		}
			n=n/10;
		}
}