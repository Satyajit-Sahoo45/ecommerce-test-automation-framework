package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {
	
	 private static Map<String, String> dataMap = new HashMap<>();
	 private static boolean isLoaded = false;
	
	public static void readData(String sheetName) throws EncryptedDocumentException, IOException {
		
		if (isLoaded) return;
		
		//	Convert physical file to java object
		FileInputStream fis = new FileInputStream("./src/test/resources/amazon-data.xlsx");
		
		//	Generate WorkBook
		Workbook wb = WorkbookFactory.create(fis);
		
		//	Fetch the Sheet
		Sheet sh = wb.getSheet(sheetName);
		
		
		// get the last row number        
        int rowLen = sh.getLastRowNum();

        for (int i = 0; i <= rowLen; i++) {
            Row row = sh.getRow(i);

            String propertyName = row.getCell(0).getStringCellValue();
            Cell	 propertyValue = row.getCell(1);

            String value = "";
            
            switch(propertyValue.getCellType()) {
            		case STRING:
            			value = propertyValue.getStringCellValue();
            			break;
            		case NUMERIC:
            			value = String.valueOf((long) propertyValue.getNumericCellValue());
            			break;
            		default:
            			System.out.println("Invalid value");
            			
            }

            dataMap.put(propertyName, value);
        }
        
        wb.close();
        isLoaded = true;	
	}
	
	public static String getData(String key) {
        return dataMap.get(key);
    }
	
	public static Map<String, String> getAllData() {
        return dataMap;
    }

}
