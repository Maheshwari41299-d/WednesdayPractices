package MethodwithRT;
class Triangle 
{
	static double area()
	{
		int b=10; 
		int a=6;
		double area =0.5*b*a;
        return area;
	}
	public static void main(String[] args) 
	{
		System.out.println(area());
	}
}
