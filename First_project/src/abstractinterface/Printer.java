package abstractinterface;

public class Printer implements Printable,Scannable{
public void print()
{
	System.out.println("PRINTING DOCUMENTS");
}

 public void scan() 
 {
 System.out.println("SCAN ALL");
 }
 public static void main(String args[])
 {
	 Printer p=new Printer();
	 p.print();
	 p.scan();
 }


 
}