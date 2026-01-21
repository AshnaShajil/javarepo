package hashsetsamples;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class SetSample {
public static void main(String args[])
{
	Set<String>names=new HashSet<String>();
	names.add("vinisha");
	names.add("athira");
	names.add("soofi");
	names.add("nithya");
//names.add("soofi"); //duplicate not allowed
	System.out.println(names);
	
	
	Set<String>moreName=new HashSet<String>();
	   moreName.add("athira");
	   moreName.add("shilpa");
	   
	   names.addAll(moreName);
	   System.out.println("after addAll: "+names);
	   
	   Set<String>temp=new HashSet<>(names);
	     temp.retainAll(moreName);
	     System.out.println("after retainAll() "+temp);
	     
	   Set<String>temp2=new HashSet<>(names);
	     temp2.removeAll(moreName);
	     System.out.println("after removeAll(): "+temp2);
	     
	   //  names.clear();//
	     System.out.println("after clear():is names empty?  "+names.isEmpty());
	   
	   
	   System.out.println(names.contains("vinisha"));
names.remove("vinisha");
    System.out.println(names);
	System.out.println("after removal of vinisha");
	System.out.println(names.size());
	
	for(String q:names)
	   {
		System.out.println(q);
		}
	

	}
	
}
