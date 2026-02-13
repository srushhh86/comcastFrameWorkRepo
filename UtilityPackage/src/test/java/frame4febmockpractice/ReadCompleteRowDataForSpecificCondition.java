package frame4febmockpractice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadCompleteRowDataForSpecificCondition {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		String expect="tc_02";
		FileInputStream fis=new FileInputStream("/Users/srushtimarihal/Downloads/VtigerTestcaseUpdated.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("org");
		int rowcount = sh.getLastRowNum();
		
		String data1=" ";
		String data2=" ";
		String data3=" ";
		String data4=" ";
		boolean flag=false;
		String data="";
		for(int i=0;i<=rowcount;i++)
		{
			
			try {
				data=sh.getRow(i).getCell(0).toString();
				if(data.equals(expect))
				{
					flag=true;
					data1=sh.getRow(i).getCell(1).toString();
					data2=sh.getRow(i).getCell(2).toString();
					data3=sh.getRow(i).getCell(3).toString();
					data4=sh.getRow(i).getCell(4).toString();
				}
			}
			catch(Exception e)
			{
				
			}
			
		}
		
		if(flag==true)
		{
			System.out.println(data+"\t"+data1+"\t"+data2+"\t"+data3+"\t"+data4);
		}
		else
		{
			System.out.println("data not found");
		}
		}
		
		
		
	}


