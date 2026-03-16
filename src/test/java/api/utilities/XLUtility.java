package api.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XLUtility {
	FileInputStream fis;
	XSSFWorkbook workbook;
	XSSFSheet sheet;
	public int getRowCount(String sheet1) throws IOException
	{
		fis=new FileInputStream("C:\\Users\\91913\\OneDrive\\Desktop\\Userdata.xlsx");
		workbook= new XSSFWorkbook(fis);
		sheet=workbook.getSheet(sheet1);
		int rows=sheet.getLastRowNum();
		int cols=sheet.getRow(0).getLastCellNum();
		return rows;	
		
	}
	public int getCellCount(String sheet1,int row) throws IOException
	{
		fis=new FileInputStream("C:\\Users\\91913\\OneDrive\\Desktop\\Userdata.xlsx");
		workbook= new XSSFWorkbook(fis);
		sheet=workbook.getSheet(sheet1);
		int cols=sheet.getRow(row).getLastCellNum();
		return cols;		
	}
	public String getCellData(String sheet1,int rownum,int colnum) throws IOException
	{
		fis=new FileInputStream("C:\\Users\\91913\\OneDrive\\Desktop\\Userdata.xlsx");
		workbook= new XSSFWorkbook(fis);
		sheet=workbook.getSheet(sheet1);
		
				DataFormatter format=new DataFormatter();
				String data=format.formatCellValue(sheet.getRow(rownum).getCell(colnum));
				workbook.close();
				fis.close();
				return data;			
	}
	

}
