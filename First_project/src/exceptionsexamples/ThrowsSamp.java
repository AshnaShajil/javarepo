package exceptionsexamples;

public class ThrowsSamp {
static void divide(int a,int b) throws ArithmeticException
{
	int c=a/b;
	System.out.println(c);
}
	public static void main(String args[])
	{
		try {
			divide(10,0);
		}
		catch(ArithmeticException ae)
		{
			System.out.println("EXCEPTION HANDLED");
		}
	}
}
