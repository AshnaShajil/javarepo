package interfaceassignment;

public class Hdfc implements Rbi {
public void recurringDeposit(double amount,int duration)
{
	double interest =(amount*rate*duration)/100;
	double returning=amount + interest ;
	System.out.println("amount get back : "+returning);
	
}
public static void main(String args[])
{
	Hdfc bank=new Hdfc();
	bank.recurringDeposit(8000, 4);
}
}
