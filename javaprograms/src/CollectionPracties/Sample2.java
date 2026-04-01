package CollectionPracties;

import java.util.ArrayList;
import java.util.Collections;

public class Sample2 {

	public static void main(String[] args) {
		ArrayList<Integer> p= new ArrayList <Integer>();
		p.add(10);
		p.add(30);
		p.add(100);
		p.add(34);
		p.add(24);
		Collections.sort(p);
		for(Object o:p)
		{
			System.out.println(o);
		}

	}

}
