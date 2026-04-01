package Reference_Variable_MPRT;
class Ellipse 
{
	double area(int a,int b)
	{
		double pi = 3.14;
		return pi*a*b;
	}
	public static void main(String[] args) 
	{
		Ellipse e = new Ellipse();
		double x = e.area(6,4);
		System.out.println(x);
	}
}
