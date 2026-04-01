package Reference_Variable_MPRT;
class Triangle 
{
	double area(int b, int h)
	{
		double r = 0.5;
		return r*b*h;
	}
	public static void main(String[] args) 
	{
		Triangle t= new Triangle();
	    double x= t.area(10,6);
		System.out.println(x);
	}
}
