package Reference_Variable_MPRT;
class Sector 
{
	double area(int r)
	{
		double pi= 1.047;
		double res=0.5*r*r*pi;
		return res;
	}
	public static void main(String[] args) 
	{
		Sector s =new Sector();
		double x = s.area(5);
		System.out.println(x);
	}
}
