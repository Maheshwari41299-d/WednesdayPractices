package MethodwithPerameterRT;
class Circle
{
	static double area(int r)
	{
		double pi =3.14;
		double res= pi*r*r;
        return res;
	}
	public static void main(String[] args) 
	{
		System.out.println(area(15));
	}
}