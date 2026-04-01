package Reference_variable;
class Trapezium 
{
	void area(int b,int h,int a)
	{
		double area=0.5*(b+h)*a;
		System.out.println(area);
	}
	public static void main(String[] args) 
	{
	  Trapezium t = new Trapezium();
	  t.area(18,33,56);
	}
}
