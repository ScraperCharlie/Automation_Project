package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
public String getDataFromExcel(String sheetname,int rowindex, int cellindex) throws Exception {
	FileInputStream fis = new FileInputStream(".//src//test//resources//TestScriptData//New Microsoft Excel Worksheet.xlsx");
	Workbook wb  = WorkbookFactory.create(fis);
	String data = wb.getSheet(sheetname).getRow(rowindex).getCell(cellindex).toString();
	return data;
	
}
public void setDataFromExcel(String sheetname , int rowindex , int cellindex) throws Exception {
	FileInputStream fis = new FileInputStream(".//src//test//resources//TestScriptData//New Microsoft Excel Worksheet.xlsx");
	Workbook wb  = WorkbookFactory.create(fis);
	wb.getSheet(sheetname).getRow(rowindex).createCell(cellindex).setCellValue("");;
	FileOutputStream fos = new FileOutputStream(".//src//test//resources//TestScriptData//New Microsoft Excel Worksheet.xlsx");
	wb.write(fos);
	 
	wb.close();
}
}
