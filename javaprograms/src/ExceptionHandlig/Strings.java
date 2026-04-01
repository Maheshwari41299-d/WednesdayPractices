package ExceptionHandlig;

public class Strings {

	public static void main(String[] args) {
		String s= "Pokeymon";
		System.out.println("Main starts");
		try {
			System.out.println(s.charAt(4));
		}
		catch( StringIndexOutOfBoundsException e)
		{
			System.out.println("invalid index");
		}
		

	}

}
