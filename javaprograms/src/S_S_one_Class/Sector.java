package S_S_one_Class;
class Sector 
{
	void area()
	{
		int r=5;
		double pi= 1.047;
		double res=0.5*r*r*pi;
		System.out.println(res);
	}
	public static void main(String[] args) 
	{
		new Sector().area();
	}
}
