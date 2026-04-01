package Pass_by_referance;
class vijaymovie
{
	void leo()
	{
		System.out.println("LEO Movie");
	}
}
class Publics
{
	static void movierelease(vijaymovie m1)
	{
	   m1.leo();	
    }
}
class Theaters
{
	public static void main(String[] args) 
	{
		vijaymovie m= new vijaymovie();
		Publics.movierelease(m);
	}
}
