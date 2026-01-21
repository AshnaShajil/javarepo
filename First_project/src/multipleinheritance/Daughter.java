package multipleinheritance;

public class Daughter extends Mother,Father
{
 void job()
 {
	 System.out.println("lala");
 }
	Daughter c= new Daughter();
	c.job();  //ambigutity---------diamond problem
	c.sing();
}

 //////java doesnot support multiple inheritance with classes beacause it can cause ambigutity when two parent  class
// have the same
// this is known as the diamond problem
// java solves this by allowing multiple inheritance through interface

