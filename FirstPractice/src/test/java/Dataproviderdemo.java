import org.testng.annotations.Test;

public class Dataproviderdemo {
@Test(dataProvider = "loginDetails")
public void login(String username,String password)
{
System.out.println(username+"==="+password);
}


@org.testng.annotations.DataProvider
public Object[][] loginDetails() {
	
	Object[][] objarr= new Object[3][2];
	
	objarr[0][0]="varsh";
	objarr[0][1]="v123";
	objarr[1][0]="divya";
	objarr[1][1]="d123";
	objarr[2][0]="manoj";
	objarr[2][1]="m123";
	
	return objarr;
	
}
}
