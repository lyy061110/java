import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
		    
		Scanner sc = new Scanner(System.in);
		boolean  flag = true;
		while(flag)
		{
			MainBank mb = null;
			System.out.println("Enter the Bank Name:(ABC, BOC, ChinaBank");
			String str = sc.next(); 
			if(str.equals("BOC"))
				mb = new BOC();
			if(str.equals("ABC"))
				mb = new ABC();
			if(str.equals("ChinaBank"))
				mb = new ChinaBank();
			System.out.println("Available Bank Features:");
			System.out.println("1. Rate Of Interest");
			System.out.println("2. Main Branch location");
			System.out.println("3. Exit");
			System.out.println("Enter operation number (1, 2 or 3)");
			int n = sc.nextInt();
			if(n==1)
				mb.rateOfInterest();
			else if(n==2)
				mb.mainBranchLocation();
			else
				flag = false;
			
		}
	}
}