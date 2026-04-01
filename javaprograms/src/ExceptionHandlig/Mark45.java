package ExceptionHandlig;

public class Mark45 {

	private static Object Finally;

	public static void main(String[] args) 
	{
		System.out.println("Main begins");
		try {
			int a= 10/0;
		}
		catch(ArithmeticException e)
		{
			System.out.println("Handled");
		}
       finally {
    	   System.out.println("Hi i'm finally");
       }
       System.out.println("Main ends");
	}

}