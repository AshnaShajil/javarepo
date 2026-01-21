package supkeyword;

public class Parent {
	int x=101;
	Parent(int a)
	{
		this("hi");
		System.out.println("THIS IS A PARENT CONSTRUCTOR");
	}
	
	Parent(String f)
	{
		
		System.out.println("STRING ARGUEMENT"+  x);
	}
void show()
{
	System.out.println("this is parent show method" +""+ x);
}
}
