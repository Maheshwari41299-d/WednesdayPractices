package ObjectClass;

public class Samplep implements Domm,Tomms
{
	public void disp() 
	{
		System.out.println("Hi");	
	}
	public void print() 
	{
		System.out.println("Hello");
	}
	public static void main(String[] args)
	{
		Samplep s= new Samplep();
		s.disp();
		s.print();
	}
}
