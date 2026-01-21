package exceptionsexamples;

public class TryCatchSample {
 public static void main(String args[])
 {
	 try {
	 int a=10;
	 int b=0;
	 int c=a/b;
	 System.out.println(c); 
	 }
	 
	 catch(Exception e) //if know the type of exp then give the name(ArithmeticException e)or the super classcalled exp
	 {
		 System.out.println("cannot divided by zero");
	 }
}
}