package com.datadrivenframeworkl;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel {
	
	static String filePath  = "./src/main/resources/TestData/A4Data.xlsx";
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream file = new FileInputStream(filePath);
		Workbook book = WorkbookFactory.create(file);
		Sheet sheet = book.getSheet("Login");
		Row row = sheet.getRow(1);
		Cell cell = row.getCell(0);
		String username = cell.getStringCellValue();
		System.out.println(username);
		Cell cell1 = row.getCell(1);
		String password = cell1.getStringCellValue();
		System.out.println(password);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
