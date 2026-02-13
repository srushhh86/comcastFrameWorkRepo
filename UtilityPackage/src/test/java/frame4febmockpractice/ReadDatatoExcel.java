package frame4febmockpractice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDatatoExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream("/Users/srushtimarihal/Downloads/VtigerTestcaseUpdated.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("org");
//		Row row = sh.getRow(1);
//		Cell col = row.getCell(2);
//		String cellvalue = col.getStringCellValue();
//		System.out.println(cellvalue);
		
		String exp="tc_02";
		
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("org");
		int row = sh.getLastRowNum();
		System.out.println(row);
		boolean flag=false;
		String data1=" ";
		String data2=" ";
		String data3=" ";
		for(int i=0;i<=row;i++)
		{
			
		String Value ="";
		try {
		Value= sh.getRow(i).getCell(0).getStringCellValue();
		System.out.println(Value);
			if(Value.equals(exp))
			{
				flag=true;
				data1=sh.getRow(i).getCell(1).getStringCellValue();
				data2=sh.getRow(i).getCell(2).getStringCellValue();
				data3=sh.getRow(i).getCell(3).getStringCellValue();
				System.out.println(data1 +"\t "+data2 +"\t" +data3);
			
			}
		}
		catch(Exception e)
		{
			
		}
			
		}
		
		if(flag==true)
		{
			System.out.println(data1 +"\t "+data2 +"\t" +data3);
		}
		else
		{
			System.out.println("not found");
		}
		
		
		wb.close();
	}

}
