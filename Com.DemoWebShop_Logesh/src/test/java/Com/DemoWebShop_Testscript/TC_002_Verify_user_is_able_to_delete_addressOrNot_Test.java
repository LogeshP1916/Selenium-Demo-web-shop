package Com.DemoWebShop_Testscript;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;
import Com.DemoWebShop_GenericUtility.BaseTest;
import Com.DemoWebShop_POM.Address_page;

public class TC_002_Verify_user_is_able_to_delete_addressOrNot_Test extends BaseTest {

	@Test
	public void addAddress() throws EncryptedDocumentException, IOException, InterruptedException {
		webDriverUtility.javaScriptScrollIntoView(driver, homePage.getAddressBtn());

		homePage.getAddressBtn().click();

		Address_page addressPage = new Address_page(driver);

		addressPage.getDeleteBtn().click();

		webDriverUtility.alertPopUp(driver);

		Thread.sleep(3000);

		webDriverUtility.webpageScreenShot(driver);

	}

}
