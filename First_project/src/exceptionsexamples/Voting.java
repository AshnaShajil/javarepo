package exceptionsexamples;

public class Voting {
static void checkAge(int age)throws InvalidException
{
	if (age<18)
	{
		throw new InvalidException("age must be 18 or above");
	}
}
public static void main(String args[])
{
	try {
		Voting.checkAge(16);
	}
catch(InvalidException i)
	{
	System.out.println(i.getMessage());
	
}
}
}
