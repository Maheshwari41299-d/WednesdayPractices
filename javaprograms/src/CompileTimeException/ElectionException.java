package CompileTimeException;

public class ElectionException extends Exception{
	private String message;
	ElectionException(String message)
	{
		this.message=message;
	}
   public String getMessage()
   {
	   return message;
   }
}
