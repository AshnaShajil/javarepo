package polymorphism;

public class Onseason  extends Offseason
{
void discount(double price)
{
	double discount= price *0.4;
	double finalamount=price-discount;
	System.out.println("AMOUNT TO PAY: "+finalamount);
}
}
