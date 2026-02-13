package AAAaFrameworkMock6Feb;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;

public class ExcelUtilityEx {
	public String getDataFromExcel(String sheetname,int rownum,int celnum) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("/Users/srushtimarihal/Downloads/new_spotifydata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetname).getRow(rownum).getCell(celnum).getStringCellValue();
		wb.close();
		return data;
	}
	
	
	public void writeDataBackInSheet(String sheetname, int row, int col, String data)
	        throws EncryptedDocumentException, IOException {

	    FileInputStream fis = new FileInputStream("/Users/srushtimarihal/Downloads/new_spotifydata.xlsx");
	    Workbook wb = WorkbookFactory.create(fis);

	    Sheet sheet = wb.getSheet(sheetname);
	    if (sheet == null) {
	        sheet = wb.createSheet(sheetname);
	    }

	    Row rownum = sheet.getRow(row);
	    if (rownum == null) {
	        rownum = sheet.createRow(row);
	       
	    }

	    Cell cell = rownum.getCell(col);
	    if (cell == null) {
	        cell = rownum.createCell(col);
	    }



	    fis.close();

	    FileOutputStream fos = new FileOutputStream(
	            "/Users/srushtimarihal/Downloads/new_spotifydata.xlsx");
	    wb.write(fos);

	    fos.close();
	    wb.close();
	}
	
	public void setDatBackToExcel(String sheet,int row,int cell,String value) throws EncryptedDocumentException, IOException

	{

		FileInputStream fis=new FileInputStream("/Users/srushtimarihal/Downloads/new_spotifydata.xlsx");

		Workbook wb = WorkbookFactory.create(fis);

		 Sheet sh = wb.getSheet(sheet);
		
		 if (sh == null) {
			    sh = wb.createSheet(sheet);
			}

		Row rw = sh.getRow(row);

		if (rw == null) {

		    rw = sh.createRow(row);

		}



		Cell cl = rw.getCell(cell);

		if (cl == null) {

		    cl = rw.createCell(cell);

		}

	    cl.setCellType(CellType.STRING);

	    cl.setCellValue(value);

	    FileOutputStream fos=new FileOutputStream("/Users/srushtimarihal/Downloads/new_spotifydata.xlsx");

	    wb.write(fos);

	    wb.close();

	}

	public int getRowCount(String sheetname) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("/Users/srushtimarihal/Downloads/new_spotifydata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowcount=wb.getSheet(sheetname).getLastRowNum()+1;
		System.out.println("excel "+rowcount);
		wb.close();
		return rowcount;

		
	}


}
