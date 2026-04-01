package Logicalprograms;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class Sample1 {

	public static void main(String[] args) {
		String s="java automation java manual sql";
		String[] ar=s.split(" ");
		
		LinkedHashMap<String,Integer>l=new LinkedHashMap<String,Integer>();
		for(int i=0;i<ar.length ;i++)
		{
		   if(!l.containsKey(ar[i]))
		   {
			   l.put(ar[i],1);
		   }
		else
		  {
		   int n=l.get(ar[i]);
		   l.put(ar[i], ++n);
		  }
		}
        for(Entry<String,Integer>o:l.entrySet())
        {
        	System.out.println(o.getKey());
        }
	 }

	}
