package AAAaFrameworkMock6Feb;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class TrailExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("/Users/srushtimarihal/Downloads/spotifydata_excel.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.createSheet("sru");
		sh.createRow(0).createCell(0).setCellValue("srushti");
		
		FileOutputStream fos=new FileOutputStream("/Users/srushtimarihal/Downloads/spotifydata_excel.xlsx");
		wb.write(fos);
		wb.close();
		
//		ExcelUtilityEx excel=new ExcelUtilityEx();
//		excel.writeDataBackInSheet("srushtihj", 0, 0, "hhii");
	}

}
