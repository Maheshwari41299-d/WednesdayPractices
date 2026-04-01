package MethodwithPerameterRT;
class Triangle 
{
	static double area(int b, int a)
	{
		double area =0.5*b*a;
        return area;
	}
	public static void main(String[] args) 
	{
	   double x=area(10,5);
		System.out.println(x);
	}
}
