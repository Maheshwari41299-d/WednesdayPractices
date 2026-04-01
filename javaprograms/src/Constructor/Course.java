package Constructor;
class Course
{
	String universeName;
	int examCost;
	
	Course(String u, int a)
	{ 
		universeName= u;
		examCost= a;
	}	
    public static void main (String[]agrs)
    {	
    Course c1= new Course("Bharadhidasan University",8000);
    Course c2= new Course("Anna University",6000);
    System.out.println(c1.universeName+"\n"+c1.examCost);
	System.out.println(c2.universeName+"\n"+c2.examCost);

    }
	}