package mypack;

class Cat extends Animal{
	int price=1233;
	void eat()
	{
		System.out.println("cat starts eating");
		
	}

	public static void main(String[] args) {
		Cat c=new Cat();
		System.out.println(c.price);
        c.sound();
        System.out.println(c.type);
        c.eat();
        
	}

}
