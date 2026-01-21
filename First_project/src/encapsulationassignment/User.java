package encapsulationassignment;

public class User {
public static void main(String args[]) 
{
	Bank o=new Bank();
	int pin=1234;
	
	o.setPin(pin); //o.setpin(1234);
	o.validatePin();
}
}
