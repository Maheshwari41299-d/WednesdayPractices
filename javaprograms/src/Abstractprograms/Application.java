package Abstractprograms;

public abstract class Application 
{
	abstract void install();

}
class Whatsapp extends Application
{
	void install()
	{
		System.out.println("Install Whatsapp");
	}
}
class Facebook extends Application
{
	void install()
	{
		System.out.println("Install Facebook");
	}
}
class Playstore
{
	static void app(Application a)
	{
		a.install();
	}
}
