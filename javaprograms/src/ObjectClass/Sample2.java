package ObjectClass;

public class Sample2 extends Tomm implements Domm
{
	public void disp()
	{
		System.out.println("Hi");
	}

	public static void main(String[] args) 
	{
		Sample2 s= new Sample2();
		s.disp();
		s.print();
		
	}

}
