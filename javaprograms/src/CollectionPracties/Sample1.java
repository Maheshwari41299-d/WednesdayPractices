package CollectionPracties;

import java.util.Collections;
import java.util.TreeSet;

public class Sample1 {

	public static void main(String[] args) {
		TreeSet<Integer> p= new TreeSet<Integer>(Collections.reverseOrder());
		p.add(10);
		p.add(30);
		p.add(100);
		p.add(34);
		p.add(24);
		for(Object o:p)
		{
			System.out.println(o);
		}

	}

}
