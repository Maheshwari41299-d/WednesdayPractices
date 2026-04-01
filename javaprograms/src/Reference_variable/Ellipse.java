package Reference_variable;
class Ellipse 
{
	void area(int a, int b)
	{
		double pi = 3.14;
		System.out.println(pi*a*b);
	}
	public static void main(String[] args) 
	{
		Ellipse e = new Ellipse();
			e.area(6,4);
	}
}
