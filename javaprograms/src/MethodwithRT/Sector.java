package MethodwithRT;
class Sector
{
	static double area()
	{
		int r=5;
		double ar =1.2;
		double res= 0.5*r*ar;
        return res;
	}
	public static void main(String[] args) 
	{
		System.out.println(area());
	}
}