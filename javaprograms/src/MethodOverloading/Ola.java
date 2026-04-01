package MethodOverloading;
class Ola 
{
	static void search(int a)
	{
		System.out.println(a);
	}
	static void search(String s)
	{
		System.out.println(s);
	}
	static void search(int a, String s)
	{
		System.out.println(a+" "+s);
	}
	static void search(String s, int a)
	{
		System.out.println(s+" "+a);
	}
	public static void main(String[] args) 
	{
		search(2);
		search("Auto");
		search(2,"Auto");
		search("Auto",2);
	}
}
