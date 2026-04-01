package NS_S_sameclass_MRT;
class Ellipse 
{
	double area()
	{
		int a= 6;
		int b= 4;
		double pi = 3.14;
		double res= pi*a*b;
		return res;
	}
	public static void main(String[] args) 
	{
		double x= new Ellipse().area();
		System.out.println(x);
	}
}
