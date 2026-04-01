package NS_S_sameclass_MRT;
class Circle
{
	double area()
	{
		int r= 5;
		double pi=3.142;
        double res = pi*r*r;
		return res;
	}
	public static void main(String[] args) 
	{
		double x =new Circle().area();
		System.out.println(x);
	}
}