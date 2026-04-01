package Stringmethods;

public class Sample {

	public static void main(String[] args) {
		String s= "java";
		int leng =s.length();
		System.out.println(leng);
		char ch= s.charAt(3);
		System.out.println(ch);
		String s1=s.toUpperCase();
		System.out.println(s1);
		String s2=s.toLowerCase();
		System.out.println(s2);
		char[] ar= s.toCharArray();
		for(int i=0; i<ar.length;i++)
		{
			System.out.println(ar[i]);
		}
		
		

	}

}
