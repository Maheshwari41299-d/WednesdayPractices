package Runtimepolymorphism;
class Browser 
{
	void App()
	{
		System.out.println("Open the app");
	}
}
class Tamilmovie extends Browser
{
	void App()
	{
		System.out.println("Play tamil movies");
	}
}
class Cricket extends Browser
{
	void App()
	{
		System.out.println("Play Cricket");
	}
}
class Kannadamovie extends Browser
{
	void App()
	{
		System.out.println("Play kannada movie");
	}
}
class Jiohotstar
{
	static void movies(Browser b)
	{
		b.App();
	}
}
class Users4
{
   public static void main(String[] args) 
	{
	   Tamilmovie t= new Tamilmovie();
	   Kannadamovie k= new Kannadamovie();
	   Jiohotstar.movies(t);
	   Jiohotstar.movies(k);
		
	}
}
