package dataProviders;

import java.io.IOException;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;

import utils.ExcelUtils;

public class TestDataProvider {
	
	@DataProvider(name = "excelData")
	public Object[][] getData() throws EncryptedDocumentException, IOException {
		
		 ExcelUtils.readData("amazon data");
		
		 Map<String, String> dataMap = ExcelUtils.getAllData();
		

	     Object[][] data = new Object[1][1];
	     data[0][0] = dataMap;

	     return data;
	}

}
