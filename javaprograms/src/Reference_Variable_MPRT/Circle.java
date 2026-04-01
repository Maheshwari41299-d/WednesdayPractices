package Reference_Variable_MPRT;
class Circle
{
	double area(int r)
	{
		double pi=3.142;
        double res = pi*r*r;
		return res;
	}
	public static void main(String[] args) 
	{
		Circle c =new Circle();
		double x=c.area(5);
		System.out.println(x);
	}
}