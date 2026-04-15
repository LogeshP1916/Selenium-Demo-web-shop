package Com.DemoWebShop_GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {

	public String readDataFromPropertiesFile(String key) throws IOException {

		FileInputStream fis = new FileInputStream(FrameWorkConstants.properteisFilePath);

		Properties pro = new Properties();

		pro.load(fis);

		String val = pro.getProperty(key);

		return val;
	}

	public String readDataFromExcelFile(String sheetName, int rowNum, int cellNum)
			throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream(FrameWorkConstants.excelFilePath);

		Workbook wb = WorkbookFactory.create(fis);

		String value = wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();

		return value;
	}

}
