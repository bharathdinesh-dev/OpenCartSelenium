package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="LoginData")
	public String[][] getLoginData() throws IOException {
//		Tacking xl file from test data
		String path=System.getProperty("user.dir")+"\\testData\\LoginTestData.xlsx";
		ExcelUtility xlUtility = new ExcelUtility(path);
		int totalRows = xlUtility.getRowCount("Sheet1");
		int totalCols = xlUtility.getCellCount("Sheet1",1);
		
		String loginData[][] = new String[totalRows][totalCols];
		
		for(int row=1;row<totalRows;row++) { //in excel 1 row contains heading that why i start the row index =1
			for(int col=0;col<totalCols;col++) {
				loginData[row-1][col]=xlUtility.getCellData("Sheet1", row, col);//inside the loginData array i used row -1 because i started row count 1 but i want to store in zeroth index of array 
			}
		}
		
		return loginData;
	}
	@DataProvider(name="RegisterData")
	public String[][] getRegisterData() throws IOException {
		String path=System.getProperty("user.dir")+"\\testData\\RegisterTestData2.xlsx";
		ExcelUtility xlUtility = new ExcelUtility(path);
		int rowCount = xlUtility.getRowCount("Sheet1");
		int cellCount = xlUtility.getCellCount("Sheet1", 1);
		
		String RegData[][] = new String[rowCount][cellCount];
		
		for (int row = 1; row < rowCount; row++) {
			for(int col=0;col<cellCount;col++) {
				RegData[row-1][col]= xlUtility.getCellData("Sheet1", row, col);}	
		}
		return RegData;
	}
}
