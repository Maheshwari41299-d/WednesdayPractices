package Methodcalling;
class Triangle 
{
	static double area()
	{
		int b =5;
		int n = 6;
		double res = 0.5*b*n;
		return res;
		
	}
	public static void main(String[] args) 
	{
		System.out.println(area());
	}
}
