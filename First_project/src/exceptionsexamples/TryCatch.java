package exceptionsexamples;

public class TryCatch {
public static void main(String args[])
{
	try {
	
	int a[]= {10,20,30};
	System.out.println(a[5]);
	
	int b=20/0;
	System.out.println(b);  
}
	catch(ArrayIndexOutOfBoundsException c) //adyam ariyannula exception peru kodukuka
	{
		System.out.println("OCCURED");
	}
	catch(Exception d)  //then arinjudtha alenghil or peru ariyanghi ath kodukuka
	{
		System.out.println("wow");
	}
	
}
}
