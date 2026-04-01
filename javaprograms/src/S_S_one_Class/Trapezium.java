package S_S_one_Class;
class Trapezium 
{
	void area()
	{
		int b= 18;
		int h=7;
		int a= 9;
		double area=0.5*(b+h)*a;
		System.out.println(area);
	}
	public static void main(String[] args) 
	{
		new Trapezium().area();
	}
}
