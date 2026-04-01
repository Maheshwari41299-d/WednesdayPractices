package MethodOverloading;
class Amazon 
{
	void serach(String s)
	{
		System.out.println(s);
	}
	void serach(int a)
	{
		System.out.println(a);
	}
	void serach(String s,int a)
	{
		System.out.println(s+" "+a);
	}
	void serach(int a,String s)
	{
		System.out.println(a+" "+s);
	}
	public static void main(String[] args) 
	{
		Amazon obj= new Amazon();
		obj.serach("Avasa");
		obj.serach(500);
		obj.serach("Fusion",350);
		obj.serach(700,"Allensolly");
		
	}
}
