package methodridingsamples;

public class Rectangle extends Shape{
 void draw()
 {
	 System.out.println("DRAWING A RECTANGLE");
 }
 
 public static void main(String args[])
 {
	 Shape s=new Circle();   ///upcasting
	 s.draw();
	 System.out.println();  //line by line
	 
	 Shape s1= new Rectangle();
	 s1.draw();
	 System.out.println();
	 
	 Shape s2=new Shape();
	 s2.draw();
 }
}
  