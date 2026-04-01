package Logicalprograms;

public class CountOdddigits {
	static int num(int n)
	{
		int count=0;
	while(n!=0)
	{
		int nos=n%10;
		if(nos%2 ==1)
		count++;
		n=n/10;
	}
	return count;

	}
	public static void main(String[] args) 
	{
		int no= num(246759322);
		System.out.println(no);
	}
}
		
		

