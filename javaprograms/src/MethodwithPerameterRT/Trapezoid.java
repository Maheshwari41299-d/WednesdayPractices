package MethodwithPerameterRT;
class Trapezoid
{
	static double area(int a,int b,int c)
	{
		double r =0.5*(a+b)*c;
        return r;
	}
	public static void main(String[] args) 
	{
		System.out.println(area(10,6,5));
	}
}