package MethodwithPerameterRT;
class Sector
{
	static double area(int a)
	{
		double ar =1.2;
		double res= 0.5*ar;
        return res;
	}
	public static void main(String[] args) 
	{
		System.out.println(area(5));
	}
}