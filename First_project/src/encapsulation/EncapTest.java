package encapsulation;

public class EncapTest {

	private String name;
	private String Id;
	private int age;
	
	public String getName()
	{
		return name;
		
	}
	
	public String getId()
	{
		return Id;
	}
	 public int getAge()
	 {
		 return age;
	 }
	 
	 public void setName(String name)
	 {
		 this.name=name;
	 }
	public void setId(String Id)
	{
		this.Id=Id;
				
		
	}
	
	public void setAge(int age)

	{
		this.age=age;
	}
	
	public static void main(String args[])
{
		EncapTest e=new EncapTest();
		e.setName("anu");
		e.setId("id100");
		e.setAge(25);
		
		
	System.out.println("Name is  "+e.getName());
	System.out.println("Id is  "+e.getId());
	System.out.println("Age is "+e.getAge());
		}
}
