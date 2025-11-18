public class Test15 {

	public static void main(String[] args) {
		fruit f = new Mango();
		f.taste();
		System.out.println(f.name+" "+f.colour);
		f.print();
		fruit f1 = new Mango();
		fruit f2 = new Mango();
		f1.taste();
		f2.taste();
		System.out.println(f1.name+""+f1.colour);
		System.out.println(f2.name+""+f2.colour);
		
	}

}