package abstarctassignments;

public class Contractor extends Employee {
	int workinghours;
	Contractor(double paymenthours,int workinghours)
	{
		super(paymenthours);
		this.workinghours= workinghours;
	}
	
	void calculateSalary()
	{
		double contractorsalary=paymenthours*workinghours;
		System.out.println(contractorsalary) ;
	}
}
