package NS_S_sameclass_MPRT;
class Circle
{
	double area(int r)
	{
		double pi=3.142;
        return pi*r*r;
	}
	public static void main(String[] args) 
	{
		double x=new Circle().area(5);
		System.out.println(x);
	}
}