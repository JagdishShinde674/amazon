package utility;

import java.awt.Font;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;

public class excelSheetUtility {

	static int rowcount = 1;
	static String sheetName = "Common Data";
	static HSSFWorkbook wb = new HSSFWorkbook();
	static HSSFSheet sheet = wb.createSheet(sheetName);
	static String writecode = System.getProperty("user.dir")+"//writeurl.xls";
	
	// code to write book a test drive..
	public static void Passcode(int sr_num, String date, String clientName, String phoneName, Double phonePrice) throws IOException {
		HSSFRow row = sheet.createRow(rowcount);
		// iterating c number of columns
		int cellUrl = 0;
		HSSFCell cellurl = row.createCell(cellUrl);
		cellurl.setCellValue(sr_num);
		int cellUrlone = 1;
		HSSFCell cellurlone = row.createCell(cellUrlone);
		cellurlone.setCellValue(date);
		int cellUrltwo = 2;
		HSSFCell cellurltwo = row.createCell(cellUrltwo);
		cellurltwo.setCellValue(clientName);
		int cellUrlthree = 3;
		HSSFCell cellurlthree = row.createCell(cellUrlthree);
		cellurlthree.setCellValue(phoneName);
		int cellUrlfour = 4;
		HSSFCell cellurlfour = row.createCell(cellUrlfour);
		cellurlfour.setCellValue(phonePrice);
		
		
		// Create a cell style with Green font
        CellStyle greenFontStyle = wb.createCellStyle();
        HSSFFont greenFont = wb.createFont();
        greenFont.setColor(IndexedColors.GREEN.getIndex());
        greenFontStyle.setFont(greenFont);
        cellurlfour.setCellStyle(greenFontStyle);
		
		
		
		FileOutputStream fileOut1 = new FileOutputStream(writecode);
		wb.write(fileOut1);

		rowcount++;
	}

	// This code is to write a row header values...
	public static void headerValues() throws IOException {
		int newrow = 0;
		HSSFRow row1 = sheet.createRow(newrow);
		
		ArrayList<String> names = new ArrayList<String>(Arrays.asList("Sr.No.","Date", "Client Name","Phone Name","Price"));
        int c=0;
		for (String cellName : names) {
			 
				HSSFCell cell = row1.createCell(c++);
				cell.setCellValue(cellName);
				
		}
		FileOutputStream fileOut3 = new FileOutputStream(writecode);
		wb.write(fileOut3);
		
		
	}

	
}


