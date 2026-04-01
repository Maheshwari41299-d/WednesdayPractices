package NS_S_sameclass_MP;
class Trapezium 
{
	void area(int b,int h,int a)
	{
		double area=0.5*(b+h)*a;
		System.out.println(area);
	}
	public static void main(String[] args) 
	{
		new Trapezium().area(18,33,56);
	}
}
