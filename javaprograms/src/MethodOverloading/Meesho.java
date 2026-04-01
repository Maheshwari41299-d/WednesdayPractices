package MethodOverloading;
class Meesho 
{
	void searchwatch(int a)
	{
		System.out.println(a);
	}
	void searchwatch(String s)
	{
		System.out.println(s);
	}
	void searchwatch(char b)
	{
		System.out.println(b);
	}
	public static void main(String[] args) 
	{
		Meesho obj= new Meesho();
		obj.searchwatch(500);
		obj.searchwatch("Fastrack");
		obj.searchwatch('F');	
	}
}
