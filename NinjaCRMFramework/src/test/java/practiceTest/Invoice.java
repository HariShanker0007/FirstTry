package practiceTest;


import static org.testng.Assert.assertEquals;

import org.jspecify.annotations.Nullable;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.BaseClass.BaseClass;

@Listeners(com.comcast.crm.ListnersUtility.ListImpClass.class)
public class Invoice extends BaseClass{
		@Test
		public void createInvoice() {
			System.out.println("Execute Create Invoice");
			String actTitle = driver.getTitle();
			Assert.assertEquals(actTitle,"Login");
			System.out.println("Step-1");
			System.out.println("Step-2");
			System.out.println("Step-3");
			System.out.println("Step-4");
		}
}
