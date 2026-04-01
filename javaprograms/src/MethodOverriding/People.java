package MethodOverriding;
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
		System.out.println("Share the story");
	}
}
class Reelpost extends Instagram
{
	void sharepost()
	{
		System.out.println("Share reel");
	}
}
class People
{
     public static void main(String[] args) 
	  {
		Storypost s= new Storypost();
		s.sharepost();
		Reelpost r= new Reelpost();
		r.sharepost();
	 }
}
