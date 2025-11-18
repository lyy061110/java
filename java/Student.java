public class Student {
// Object Data
	String name;
	int sid;
	int age;
	// constructor
	Student(String str,int s, int a)  // Parameterized  constructor
	{
		name = str;
		sid = s;
		age = a;
	}
	// Object Behavior
	public void print()
	{
		String name="John";  // local variable
		System.out.println(this.name+" "+sid+" "+age+" "+name);
	}
}
