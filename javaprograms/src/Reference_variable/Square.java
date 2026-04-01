package Reference_variable;
class Square 
{
	void area(int a)
	{
	  int x=a*a;
	  System.out.println(x);
	}
	public static void main(String[] args) 
	{
		Square s = new Square();
		s.area(6);
	}
}
