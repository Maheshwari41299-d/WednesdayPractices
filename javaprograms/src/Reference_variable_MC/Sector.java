package Reference_variable_MC;
class Sector 
{
	void area()
	{
		int r=5;
		double ar= 1.2;
		double res= 0.5* r*ar;
		System.out.println(res);
	}
	public static void main(String[] args) 
	{
		Sector s= new Sector();
		s.area();
	}
}