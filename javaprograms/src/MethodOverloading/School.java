package MethodOverloading;
class School 
{
	void students(int a)
	{
		System.out.println(a);
	}
	void students(String s)
	{
		System.out.println(s);
	}
	void students(int a, String s)
	{
		System.out.println(a+" "+s);
	}
	public static void main(String[] args) 
	{ 
		School obj= new School();
		obj.students(1000);
		obj.students("BGS World School");
		obj.students(1000,"BGS World School");
		
	}
}
