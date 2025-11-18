public class BMWBike extends Bike{ //Sub Class

	void Print()
	{
		System.out.println(super.name+" "+super.colour);
	}
	BMWBike()
	{
		super.name = "BMW Bike";
		super.colour = "Black";
	}
}