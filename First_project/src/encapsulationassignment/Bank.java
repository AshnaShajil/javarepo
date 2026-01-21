package encapsulationassignment;

public class Bank {

	private int pin;
	public void setPin(int pin)
	{
		this.pin=pin;
	}
	
	public void validatePin()
	{
		if (pin==1001||pin==1234||pin==1212)
		{
			System.out.println("pin is valid,amount withdrawed successfully");
		}
		else
		{
			System.out.println("pin is incorrect,transaction failed");
		}
	}
	}
