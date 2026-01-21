package listinterfacesamples;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ArrayListSamp {
public static void main(String args[])
{
	ArrayList<String>fruits=new ArrayList<String>();
	
	fruits.add("banana");
	fruits.add("mango");
	fruits.add("orange");
	
	System.out.println(fruits);
	fruits.add(0,"grapes");
	System.out.println(fruits);
	System.out.println(fruits.get(3));
	fruits.set(2,"kiwi");
	System.out.println(fruits);
	fruits.remove(1);
	System.out.println(fruits);
	System.out.println(fruits.size());
	//fruits.clear();clear all elements
	System.out.println(fruits);
	Collections.sort(fruits); //then print it
	System.out.println(fruits);
	
	for(int i=0;i<fruits.size();i++)
	{
		System.out.println(fruits.get(i));
	}
	
	for(String f:fruits)
	{
		System.out.println(f);
		
	}
	Iterator<String>it=fruits.iterator();
	while(it.hasNext())
	{
		System.out.println(it.next());
	}
	
	ArrayList<Integer>wow=new ArrayList<Integer>();
	
	wow.add(1);
	wow.add(2);
	wow.add(3);
	wow.add(4);
	 System.out.println(wow);
	  
	 wow.add(0,1234);
	 System.out.println(wow);
	 
	
	 System.out.println(wow.get(2));
	 System.out.println(wow.size());
	 
	 for (int i=0;i<wow.size();i++)
	 {
		 System.out.println(wow.get(i));
	 }
			 for(int c:wow)
			 {
				 System.out.println(c);
				 
			 }
	 
	 ArrayList list=new ArrayList();//without generic
	 list.add("java");
	 list.add("apple");
	 list.add(20);
	 list.add(4.5);
	 list.add(true);
	 System.out.println(list);
	 
}
}
