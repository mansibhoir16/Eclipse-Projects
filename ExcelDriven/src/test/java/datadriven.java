import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class datadriven {

	
	public static void main(String args[]) throws IOException {
		
		//Create object of workbook
		//File inputstream argument
		FileInputStream fis = new FileInputStream("C:\\Users\\hp\\Downloads\\DemoData.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		
		//Get no of sheet present in workbook
		int sheets = workbook.getNumberOfSheets();
		for(int i=0; i<sheets; i++) {
			
			if(workbook.getSheetName(sheets).equals("Input")) {
				
				//Perform operations
				XSSFSheet inputsheet = workbook.getSheetAt(i);
				//Iterate through the rows
				Iterator<Row> rows = inputsheet.iterator();
				//to get first row use next
				Row firstrow = rows.next();
				//Iterate through the cell after coming to the first row
				int k=0;
				int column = 0;
				Iterator<Cell> Ce = firstrow.cellIterator();
				while(Ce.hasNext()) {
					Cell CellValue = Ce.next();
					if(CellValue.getStringCellValue().equalsIgnoreCase("TestCases")) {
						column = k;	
					}
					k++;
				}
				System.out.println(column);
			}
			
		}
		
	}
}
