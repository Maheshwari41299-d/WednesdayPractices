package MethodHiding;
class Bookmyshow 
	{
		void book()
		{
			System.out.println("Normal ticket");
		}
	}
	class Movieticket extends Bookmyshow
	{
		void book()
		{
			super.book();
			System.out.println("book movie ticket");
		}
	}
	class Concertticket extends Bookmyshow
	{
		void book()
		{
			super.book();
			System.out.println("book concert ticket");
		}
	}
	class User3
	{
		public static void main(String[] args) 
		{
			Concertticket c= new Concertticket();
			c.book();
		}
	}
