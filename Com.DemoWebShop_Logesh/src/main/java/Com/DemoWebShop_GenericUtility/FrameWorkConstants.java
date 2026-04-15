package Com.DemoWebShop_GenericUtility;

public interface FrameWorkConstants {

	JavaUtility jutil = new JavaUtility();
	

	String excelFilePath = "./src/test/resources/testData/addressData.xlsx";

	String properteisFilePath = "./src/test/resources/testData/commonData.properties";

	String screenshotPath = "./screenshots/" + jutil.LocalDateAndTime() + ".png";
	
	String listerScreenshotPath="./listenersScreenshots" + jutil.LocalDateAndTime()+".png";

	String reportsPath = "./reports/" + jutil.LocalDateAndTime() + ".png";

}
