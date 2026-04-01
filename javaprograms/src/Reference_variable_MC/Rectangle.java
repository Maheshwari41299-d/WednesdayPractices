package Reference_variable_MC;
class Rectangle 
{
	void area()
	{
		int w =6;
		int n=3;
		double r = w*n;
		System.out.println(r);
	}
	public static void main(String[] args) 
	{
		Rectangle r= new Rectangle();
		r.area();
	}
}
