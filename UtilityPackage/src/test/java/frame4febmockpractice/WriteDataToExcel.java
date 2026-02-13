package frame4febmockpractice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataToExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream("/Users/srushtimarihal/Downloads/VtigerTestcaseUpdated.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sh = wb.getSheet("contacts");
		Cell cel = sh.createRow(2).createCell(0);
		
		cel.setCellType(CellType.STRING);
		cel.setCellValue("srushti");
		
		FileOutputStream fos=new FileOutputStream("/Users/srushtimarihal/Downloads/VtigerTestcaseUpdated.xlsx");
		wb.write(fos);
		wb.close();
	}
	

}
