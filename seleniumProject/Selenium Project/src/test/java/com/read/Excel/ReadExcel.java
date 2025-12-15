package com.read.Excel;

import java.io.IOException;

import org.apache.commons.collections4.Get;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ReadExcel {
	@Test
	public static String[] [] readExcelData() throws IOException{
		
		DataFormatter formatter = new DataFormatter();
		XSSFWorkbook workbook =new XSSFWorkbook("D\\TestingBatch272\\SeleniumTestPractice\\src\\main\\resouces\\RegisterPage.x");
		XSSFSheet sheet= workbook. getSheet("Sheet1");
		
		int numberOfRows=sheet.getLastRowNum();
		int numberOfcolumn=sheet.getRow(0).getLastCellNum();
		String str[][]=new String[numberOfRows][numberOfcolumn];
		
		for(int i=0;i<numberOfRows;i++);
		{
			
			XSSFRow row=sheet.getRow(numberOfRows+1);
			for (int j=0;j<numberOfcolumn;j++);
			{
				str[numberOfRows][numberOfcolumn]=formatter.formatCellValue(row.getCell(numberOfcolumn));
			}
		}
		return str;
		
	}
}
	


