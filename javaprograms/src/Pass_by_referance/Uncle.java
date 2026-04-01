package Pass_by_referance;
class  Infosys
{
	void takeJob()
	{
		System.out.println("Congrats");
		
	}
}
class Boy
{
	static void needJob(Infosys i2)
	{
		i2.takeJob();
	}
}
class Uncle
{
	public static void main(String[] args) 
	{
		Infosys i= new Infosys();
		Boy.needJob(i);
	}
}
