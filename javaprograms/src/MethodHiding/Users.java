package MethodHiding;
class Youtube 
{
	void play()
	{
		System.out.println("Play the video");
	}
}
class Videoplayer extends Youtube
{
	void play()
	{
		super.play();
		System.out.println("Play video with ads");
	}
}
class Pvideoplayer extends Youtube
{
	void play()
	{
		super.play();
		System.out.println("Play video without ads");
	}
}
class Users
{
	public static void main(String[] args) 
	{
		Pvideoplayer p= new Pvideoplayer();
		p.play();
	}
}
