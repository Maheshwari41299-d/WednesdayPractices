package Hybridinheritance;
class Company 
{
	void info()
	{
		System.out.println("Company has DEV & TE's");
	}
}
class Developers extends Company
{
	void developer()
	{
		System.out.println("Devloper write code");
	}
}
class Tester extends Company
{
	void test()
	{
		System.out.println("Tester will test the software");
	}
}
class Seniordev extends Company
{
	void review()
	{
		System.out.println("Senior dev review code");
	}
	public static void main(String[] args) 
	{
		Seniordev s = new Seniordev();
        s.info();
        s.review();

        Developers d = new Developers();
        d.info();
        d.developer();

        Tester t = new Tester();
        t.info();
        t.test();
	}
}
