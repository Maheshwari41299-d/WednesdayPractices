package Pass_by_referance;
class Docters
{
	void cancer()
	{
		System.out.println("Cancer Patient");
	}
}
class Patient
{
	static void patientdetails(Docters d1)
	{
	   d1.cancer();	
    }
}
class Hospital
{
	public static void main(String[] args) 
	{
		Docters d= new Docters();
		Patient.patientdetails(d);
	}
}
