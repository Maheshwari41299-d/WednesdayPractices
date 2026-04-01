package Stringmethods;

public class Demo {

	public static void main(String[] args) 
	{
		String s= "MANUAL";
		int n= s.length();
		int count=0;
		for(int i=0; i<n; i++)
		{
			char ch= s.charAt(i);
			if(ch=='A')
				count++;
		}
		System.out.println(count);
			
		}
		
	}
