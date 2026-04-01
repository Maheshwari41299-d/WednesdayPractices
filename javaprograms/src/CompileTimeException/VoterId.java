package CompileTimeException;

public class VoterId {
	static void login(int age) throws ElectionException
	{
		if(age>=18)
		{
			System.out.println("you can vote");
		}
		else
		{
			throw new ElectionException("not eligible");
		}
	}

	public static void main(String[] args) {
		try {
			login(17);
		}
		catch(ElectionException e)
		{
			System.out.println(e.getMessage());
		}

	}

}
