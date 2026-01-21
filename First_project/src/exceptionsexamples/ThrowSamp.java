package exceptionsexamples;

public class ThrowSamp {
public static void main(String args[])
{
	int age=20;
			if (age<18)
			{
				throw new ArithmeticException("not eligible") ;
				}				
			System.out.println("eligible for vote");
			
}
}
