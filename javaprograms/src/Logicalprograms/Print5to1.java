package Logicalprograms;

public class Print5to1 {

	public static void main(String[] args) {
		int n=12345;
		int rev=0;
		while(n!=0)
		{
			int rem=n%10;
			rev=rev*5+rem;
			n=n/10;
			System.out.println(rem);	
		}

	}

}
