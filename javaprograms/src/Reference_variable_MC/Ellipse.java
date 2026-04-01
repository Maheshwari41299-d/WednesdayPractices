package Reference_variable_MC;
class Ellipse 
{
	void area()
	{
	double pi=3.142;
	int a=5;
	int b=6;
	double n = pi*a*b;
	System.out.println(n);
	}
	public static void main(String[] args) 
	{
		Ellipse e= new Ellipse();
		e.area();
	}
}
