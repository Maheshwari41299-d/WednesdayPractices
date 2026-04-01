package NS_S_sameclass_MP;
class Sector 
{
	void area(int r)
	{
		double pi= 1.047;
		double res=0.5*r*r*pi;
		System.out.println(res);
	}
	public static void main(String[] args) 
	{
		new Sector().area(5);
	}
}
