import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo1 {

	@Test(dataProvider = "loginDetails")
	
	public void login(String un, String pw) {
		System.out.println(un+"==="+pw);
	}
	
	@DataProvider
	public Object[][] loginDetails() {
		Object[][] objarr= new Object[3][2];
		
		objarr[0][0]="harini";
		objarr[0][1]="h123";
		objarr[1][0]="kaveri";
		objarr[1][1]="k123";
		objarr[2][0]="priya";
		objarr[2][1]="p123";
		
		return objarr;
	}
}
