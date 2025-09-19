package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	public FileInputStream fis;
	public FileOutputStream fos;
	public XSSFWorkbook workbook;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;

	String filepath;

	public ExcelUtility(String filepath) {
		this.filepath = filepath;

	}

	public int getRowCount(String sheetName) throws IOException {

		fis = new FileInputStream(filepath);
		workbook = new XSSFWorkbook(fis);
		sheet = workbook.getSheet(sheetName);
		int rowcount = sheet.getLastRowNum();
		workbook.close();
		fis.close();
		return rowcount;

	}

	public int getCellCount(String sheetName, int rownum) throws IOException {

		fis = new FileInputStream(filepath);
		workbook = new XSSFWorkbook(fis);
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rownum);
		int cellcount = row.getLastCellNum();
		workbook.close();
		fis.close();
		return cellcount;

	}

	public String getCellData(String sheetName, int rownum, int colnum) throws IOException {

		fis = new FileInputStream(filepath);
		workbook = new XSSFWorkbook(fis);
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rownum);
		cell = row.getCell(colnum);
		DataFormatter formatter = new DataFormatter();

		String data = formatter.formatCellValue(cell);// Return formating value as an string formate

		workbook.close();
		fis.close();
		return data;

	}

//	public void setCelData(String sheetName, int rownum, int colnum, String data) throws IOException {
//
//		File xlfile = new File(filepath);
//		if (!xlfile.exists())// if file is not exist, create an new file
//		{
//			workbook = new XSSFWorkbook(filepath);
//			fos = new FileOutputStream(filepath);
//			workbook.write(fos);
//
//		}
//
//		fis = new FileInputStream(filepath);
//		workbook = new XSSFWorkbook(fis);
//		if (workbook.getSheetIndex(sheetName) == -1) // if sheet not exists then create new sheet
//		{
//			workbook.createSheet(sheetName);
//			sheet = workbook.getSheet(sheetName);
//
//		}
//		if (sheet.getRow(rownum) == null) {// if row is not exists create new row
//			sheet.createRow(rownum);
//			row = sheet.getRow(rownum);
//			cell = row.createCell(colnum);
//			cell.setCellValue(data);
//			fos = new FileOutputStream(filepath);
//			workbook.write(fos);
//			workbook.close();
//			fis.close();
//			fos.close();
//
//		}
//
//	}

}
