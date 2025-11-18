public class BOC extends GovtRules implements MainBank, IntRules{

	String name = "BOC";
	@Override
	public void rateOfInterest() {
         System.out.println("7%");		
	}
	@Override
	public void mainBranchLocation() {
        System.out.println("Shanghai");		
	}
        void printName()
        {
            System.out.println(name);		

	}
		@Override
		public void intRules() {
            System.out.println("Follow Int Rules file");		

		}
	
	

}