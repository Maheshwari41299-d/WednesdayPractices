package NS_S_sameclass_MRT;
class Sector 
{
	double area()
	{
		int r= 5;
		double pi= 1.047;
		double res=0.5*r*r*pi;
		return res;
	}
	public static void main(String[] args) 
	{
		double x= new Sector().area();
		System.out.println(x);
	}
}
