package abstarctassignments;

abstract class Employee {
	double paymenthours;
Employee(double paymenthours)
{
	this.paymenthours=paymenthours;
}

	abstract void calculateSalary();
}

