package NS_S_sameclass_MPRT;
class Triangle 
{
	double area(int b, int h)
	{
		double r = 0.5;
		return r*b*h;
	}
	public static void main(String[] args) 
	{
		double x= new Triangle().area(10,6);
		System.out.println(x);
	}
}
