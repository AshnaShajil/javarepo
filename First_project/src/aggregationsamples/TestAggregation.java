package aggregationsamples;

public class TestAggregation {

	public static void main(String[] args) {
      Address address=new Address("Tvm","Kerala","India");
      Employee e=new Employee(1,"Sara",address);
      
      Employee e1=new Employee(2,"Sana",address);
      
      Employee e2=new Employee(3,"Rahul",address);
       
      Address address1=new Address("chennai","tamil nadu","India");
      Employee e3=new Employee(4,"kunju",address1);
      
      e.display();
      System.out.println();  //to get linebyline
      e1.display();
      System.out.println();
      e2.display();
      System.out.println();
      e3.display();
      z
   }

}
