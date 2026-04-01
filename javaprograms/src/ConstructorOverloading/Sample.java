package ConstructorOverloading;

public class Sample {
	Sample(int a)
	{
		System.out.println(a);
	}
    Sample(String s)
    {
    	System.out.println(s);
    }
    Sample(int a, String s)
    {
    	System.out.println(a+" "+s);
    }
    Sample(String s, int a)
    {
    	System.out.println(s+" "+a);
    }
	public static void main(String[] args) {
		new Sample(10);
		new Sample("HI");
		new Sample(10,"Hi");
		new Sample("HI",10);
		

	}

}
