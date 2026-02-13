package frame4febmockpractice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritingDataBackToExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("/Users/srushtimarihal/Downloads/VtigerTestcaseUpdated.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sh = wb.getSheet("org");
		Row row = sh.getRow(1);
		Cell col = row.createCell(8);
		
	//	col.setCellType(CellType.STRING);
		col.setCellValue("96889");
		
		FileOutputStream fos=new FileOutputStream("/Users/srushtimarihal/Downloads/VtigerTestcaseUpdated.xlsx");
		wb.write(fos);
		
	String st =wb.getSheet("org").getRow(1).getCell(8).getStringCellValue();
	System.out.println(st);
		
		wb.close();
	}

}
