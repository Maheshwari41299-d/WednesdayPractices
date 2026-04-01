package NS_S_sameclass_MRT;
class Trapezium 
{
	double area()
	{
		int b= 18;
		int h= 33;
		int a= 56;
		double res = 0.5*(b+h)*a;
		return res;
	}
	public static void main(String[] args) 
	{
		double x= new Trapezium().area();
		System.out.println(x);
	}
}
