package NS_S_sameclass_MRT;
class Triangle 
{
	double area()
	{
		int b= 10;
		int h = 6;
		double r = 0.5;
		double res=r*b*h;
		return res;
	}
	public static void main(String[] args) 
	{
		double x= new Triangle().area();
		System.out.println(x);
	}
}
