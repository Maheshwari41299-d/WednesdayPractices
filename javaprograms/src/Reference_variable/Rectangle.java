package Reference_variable;
class Rectangle 
{
    void area(int w, int h)
    {
        System.out.println(w*h);
    }
   public static void main(String[] args) 
    {
	Rectangle r = new Rectangle();
	r.area(10,6);
    }
}
