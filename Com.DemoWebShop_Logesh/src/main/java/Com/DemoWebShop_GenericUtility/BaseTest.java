package Com.DemoWebShop_GenericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Com.DemoWebShop_POM.Home_page;
import Com.DemoWebShop_POM.Login_page;
import Com.DemoWebShop_POM.Welcome_Page;

public class BaseTest {

	public WebDriver driver;

	public static WebDriver sdriver;

	public FileUtility fileUtility = new FileUtility();

	public ExtentSparkReporter spark;

	public ExtentReports reports;

	public ExtentTest test;

	public Welcome_Page welcomePage;

	public Login_page loginPage;

	public Home_page homePage;
	
	public WebDriverUtility webDriverUtility= new WebDriverUtility();

	@BeforeSuite
	public void bs() {
		System.out.println(" @BeforeSuite  Database connected");
	}

	@BeforeTest
	public void bt() {
		System.out.println(" @BeforeTest  Reports Started");
		spark = new ExtentSparkReporter(FrameWorkConstants.reportsPath);

		reports = new ExtentReports();
		reports.attachReporter(spark);

		test = reports.createTest("Address Module");
	}

	@BeforeClass
	public void bc() throws IOException {
		String browser = fileUtility.readDataFromPropertiesFile("browserName");

		String url = fileUtility.readDataFromPropertiesFile("baseurl");
		
		
		/*
		 * String browser= System.getProperty("browserName"); String url =
		 * System.getProperty("url");
		 */

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}

		else if (browser.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		}

		else if (browser.equalsIgnoreCase("Firefox")) {

			Reporter.log("Firefox brpwser application is not there in your device", true);
			
			test.log(Status.WARNING, "Browser does exist in your device");
		}

		else {
			Reporter.log("Provide valid browserName");
			test.log(Status.FAIL, "Invalid browsername");
		}
		
//		test.log(Status.INFO, "browser lanuched");
		sdriver = driver;

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get(url);
	}

	@BeforeMethod
	public void bm() throws IOException {
		System.out.println(" @BeforeMethod   Login ");

		welcomePage = new Welcome_Page(driver);

		welcomePage.getLogin_btn().click();

		loginPage = new Login_page(driver);

		loginPage.getEmailTextField().sendKeys(fileUtility.readDataFromPropertiesFile("emailId"));

		loginPage.getPasswordTextField().sendKeys(fileUtility.readDataFromPropertiesFile("password"));

		loginPage.getLoginBtn().click();

		homePage = new Home_page(driver);

	}
  // @Test will execute then only run remaining @after
	@AfterMethod
	public void Am()

	{
		System.out.println("@AfterMethod Logout");

		homePage.getLogoutBtn().click();
	}

	@AfterClass
	public void Ac() throws InterruptedException

	{
		System.out.println("@AfterMethod Browser closed");
		
//		test.log(Status.INFO, "Browser Closed");

		Thread.sleep(2000);

		driver.quit();

	}

	@AfterTest
	public void AT()

	{
		System.out.println("AfterTest Reports closed");
		reports.flush();
	}

	@AfterSuite
	public void As()

	{
		System.out.println("@AfterMethod Database disconnected");
	}

}
