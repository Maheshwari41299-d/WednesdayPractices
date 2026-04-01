package MethodOverloading;
class Flipkart 
{
	void buyshoes(int a)
	{
		System.out.println(a);
	}
	void buyshoes(String s)
	{
		System.out.println(s);
	}
	void buyshoes(int a,String s)
	{
		System.out.println(a+" "+s);
	}
	public static void main(String[] args) 
	{ 
		Flipkart obj= new Flipkart();
		obj.buyshoes(7000);
		obj.buyshoes("Puma");
		obj.buyshoes(7000,"Puma");	
	}
}
