package MethodOverriding;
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
		System.out.println("Play the videos");
	}
}
class Pvideoplayer extends Youtube
{
	void play()
	{
		System.out.println("Video without ads");
    }
}
class Users
{
public static void main(String[] args) 
	{
	   Videoplayer v= new Videoplayer();
	   Pvideoplayer p = new Pvideoplayer();
	   v.play();
	   p.play();
		
	}
}
