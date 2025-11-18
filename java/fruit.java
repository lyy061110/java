public abstract class fruit {
    String name = "Fruit";
    String colour = "Yellow";
    

    void print()
    {
    	System.out.println("I am a Fruit");
    }
    abstract void prize();  // abstract method
     void taste()
    {
    	System.out.println(name+" is very tasty");
    }
}
