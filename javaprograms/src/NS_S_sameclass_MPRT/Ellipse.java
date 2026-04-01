package NS_S_sameclass_MPRT;
class Ellipse 
{
	double area(int a, int b)
	{
		double pi = 3.14;
		return pi*a*b;
	}
	public static void main(String[] args) 
	{
		double x= new Ellipse().area(6,4);
		System.out.println(x);
	}
}
