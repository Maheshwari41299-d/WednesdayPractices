package Multilevel;
class Country 
{
	void name()
	{
		System.out.println("country is india");
	}
}
class States extends Country
{
	void capital()
	{
		System.out.println("state is tamilnadu");
	}
}
class City extends States
{
	void place()
	{
		System.out.println("city is eraiyur");
	}

public static void main(String[] args) 
	{
	   City c= new City();
	   c.name();
	   c.capital();
	   c.place();	
	}
}
