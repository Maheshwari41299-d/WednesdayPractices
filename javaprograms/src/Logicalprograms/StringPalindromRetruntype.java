package Logicalprograms;

public class StringPalindromRetruntype
	{
	static String palin(String s)
	{
			String rev="";
			for(int i=s.length()-1;i>=0;i++)
			{
				char ch= s.charAt(i);
				rev= rev+ch;
			}
			return(s.equals(rev)?"Palindrom":"Not a Palindrom");
	}
	public static void main(String[] args) 
	{
		String s= palin("Amma");
		System.out.println(s);

	}

}
