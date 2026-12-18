

	
	

	import java.io.FileInputStream;
	import java.io.IOException;

	import org.apache.poi.EncryptedDocumentException;
	import org.apache.poi.ss.usermodel.Cell;
	import org.apache.poi.ss.usermodel.DataFormatter;
	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	public class FetchDataFromXlFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream(".//src//test//resources//TestScriptData//New Microsoft Excel Worksheet.xlsx"); //connect
	// Workbook wb=WorkbookFactory.create(fis);  //create empty object and load it in one line //works for both .xls and .xlsx.
	XSSFWorkbook wb=new XSSFWorkbook(fis); //only for .xlsx files.
	// Sheet sh = wb.getSheetAt(1);      // IllegalArgumentException- if the sheet index does not exist
	Sheet sh = wb.getSheet("org"); //NullPointerException- if the sheet name in not exist
	Row row = sh.getRow(1);   //NullPointerException- if the row index is empty (also if the cell holds no value)
	Cell cell = row.getCell(2);  //NullPointerException- if the cell index is empty(also if the cell holds no value)

	// Cell cell=wb.getSheet("Animals").getRow(2).getCell(3); //method chaining

	// String value = cell.toString();
	// String value = cell.getStringCellValue();
	// double value = cell.getNumericCellValue();  //IllegalStateException
	// boolean value = cell.getBooleanCellValue(); //IllegalStateException

	// we don't know what type of value might be stored in the cell , so we can't use respective getter method. Instead we will format all the type to
	// String type.
	DataFormatter df=new DataFormatter();
	String value = df.formatCellValue(cell);
	System.out.println(value);




	}

	}

