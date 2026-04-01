package MethodwithPerameterRT;
class Ellipes
{
	static double area(int a,int b)
	{
		double pi =3.142;
		double res= pi*a*b;
        return res;
	}
	public static void main(String[] args) 
	{
		System.out.println(area(6,4));
	}
}