package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	public FileInputStream fi;
	public FileOutputStream fo;
	public XSSFWorkbook workBook;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	public XSSFCellStyle style;
	String path;

	public ExcelUtility(String path) {
		this.path=path;
	}
	
	public int getRowCount(String sheetName) throws IOException {
		fi=new FileInputStream(path);
		workBook =new XSSFWorkbook(fi);
		sheet = workBook.getSheet(sheetName);
		int rowCount = sheet.getLastRowNum();
		workBook.close();
		fi.close();
		return rowCount;	
	}
	
	public int getCellCount(String sheetName,int rowNum) throws IOException {
		fi = new FileInputStream(path);
		workBook = new XSSFWorkbook(fi);
		sheet = workBook.getSheet(sheetName);
		row = sheet.getRow(rowNum);
		short cellCount = row.getLastCellNum();
		workBook.close();
		fi.close();
		return cellCount;
	}
	
	public String getCellData(String sheetName,int rowNum,int column) throws IOException {
		fi = new FileInputStream(path);
		workBook = new XSSFWorkbook(fi);
		sheet = workBook.getSheet(sheetName);
		row = sheet.getRow(rowNum);
		cell = row.getCell(column);
		
		String data;
		
		try{
		DataFormatter formatter = new DataFormatter();
		data = formatter.formatCellValue(cell);
		}catch(Exception e) {
			data="";
		}
		
		workBook.close();
		fi.close();
		
		return data;
		
	}
	
	public void setCellData(String sheetName,int rowNum,int column,String data) throws IOException {
		File xlfile = new File(path);
//		If file is not exit 
		if(!xlfile.exists()) {
			workBook = new XSSFWorkbook();
			fo = new FileOutputStream(path);
			workBook.write(fo);
		}
		
		fi = new FileInputStream(path);
		workBook = new XSSFWorkbook(fi);
		
//		If sheet is not exist 
		if(workBook.getSheetIndex(sheetName)==-1) {
			workBook.createSheet(sheetName);}
		
		sheet = workBook.getSheet(sheetName);
//		if row is not exist 
		if(sheet.getRow(rowNum)==null) {
			sheet.createRow(rowNum);
		}
		row = sheet.getRow(rowNum);
		
		cell = row.createCell(column);
		cell.setCellValue(data);
		fo = new FileOutputStream(path);
		workBook.write(fo);
		
		workBook.close();
		fo.close();
		fi.close();
		
	}
	
	public void fillGreen(String sheetName,int rowNum,int column) throws IOException {
		fi = new FileInputStream(path);
		workBook = new XSSFWorkbook(fi);
		sheet = workBook.getSheet(sheetName);
		row = sheet.getRow(rowNum);
		cell = row.getCell(column);
		
		style =workBook.createCellStyle();
		style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell.setCellStyle(style);
		fo = new FileOutputStream(path);
		workBook.write(fo);
		workBook.close();
		fo.close();
		fi.close();
	}
	
	public void fillRed(String sheetName,int rowNum,int column) throws IOException {
		fi = new FileInputStream(path);
		workBook = new XSSFWorkbook(fi);
		sheet = workBook.getSheet(sheetName);
		row = sheet.getRow(rowNum);
		cell = row.getCell(column);
		
		style =workBook.createCellStyle();
		style.setFillForegroundColor(IndexedColors.RED.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell.setCellStyle(style);
		fo = new FileOutputStream(path);
		workBook.write(fo);
		workBook.close();
		fo.close();
		fi.close();
	}
}
