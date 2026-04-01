package Pass_by_referance;
class Whatsapp 
{
	void install()
	{
		System.out.println("Chat");
	}
}
class User
{
	static void download(Whatsapp W2)
	{
		W2.install();
	}
}
class Playstore
{
	public static void main(String[] args) 
	{
		Whatsapp w= new Whatsapp();
		User.download(w);
	}
}
