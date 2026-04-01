package ConstructorChaining;

public class Sample {
	Sample(int a)
	{
		System.out.println(a);
	}
	Sample(String s)
	{
		this(10);
		System.out.println(s);
	}
	Sample(int a, String s)
	{
		this("Hello");                                                                                                                                                                                              
		System.out.println(a+" "+s);
	}
	Sample(String s, int a)
	{
		this(10,"Hello");
		System.out.println(s+" "+a);
	}
	

	public static void main(String[] args)
	{
		new Sample("Hello",10);
	}

}
