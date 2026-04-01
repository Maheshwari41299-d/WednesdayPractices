package Pass_by_referance;
class College
{
	void pabcas()
	{
		System.out.println("Pabcas Students");
	}
}
class Students
{
	static void adimissions(College c1)
	{
	   c1.pabcas();	
    }
}
class University
{
	public static void main(String[] args) 
	{
		College c= new College();
		Students.adimissions(c);
	}
}
