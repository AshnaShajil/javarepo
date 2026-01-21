package supkeyword;

public class Child extends Parent {
	int y=20;
	Child(){
		super(123);
		System.out.println(y);
	}
	
 void showCase()
 {
	 super.show();
	 System.out.println("Child show method"+ " "+y);
	 System.out.println(super.x);
 }

public static void main(String args[])
{
	Child c= new Child();
	c.showCase();
}
}