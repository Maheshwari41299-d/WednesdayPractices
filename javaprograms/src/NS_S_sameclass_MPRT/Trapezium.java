package NS_S_sameclass_MPRT;
class Trapezium 
{
	double area(int b,int h,int a)
	{
		double area=0.5*(b+h)*a;
		return area;
	}
	public static void main(String[] args) 
	{
		double x = new Trapezium().area(18,33,56);
		System.out.println(x);
	}
}
