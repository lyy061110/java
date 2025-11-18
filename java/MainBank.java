public interface MainBank {
    
	String name = "Main Bank";  //  bydefault static variable
	void rateOfInterest();
	void mainBranchLocation();
	static void bankCEO()  // From Java Version 8
	{
		System.out.println("Eric.");
	}
	default void bankType()  // From Java Version 8
	{
		System.out.println("National Bank");
	}
}
