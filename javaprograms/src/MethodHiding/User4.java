package MethodHiding;
class Instagram 
{
	void sharepost()
	{
		System.out.println("Share normal post");
	}
}
class Storypost extends Instagram
{
	void sharepost()
	{
		super.sharepost();
		System.out.println("Share story");
	}
}
class Reelpost extends Instagram
{
	void sharepost()
	{
		super.sharepost();
		System.out.println("Share reel");
	}
}
class User4
{
    public static void main(String[] args) 
	{
		Reelpost r= new Reelpost();
		r.sharepost();	
	}
}
