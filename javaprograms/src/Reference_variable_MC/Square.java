package Reference_variable_MC;
class Square 
{
	void area()
	{
		int a =6;
		double r = a*a;
		System.out.println(r);
	}
	public static void main(String[] args) 
	{
		Square s= new Square();
		s.area();
	}
}