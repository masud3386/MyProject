package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name = "LoginData")
	public String[][] getdata() throws IOException {
		String filepath = "./TestData/logindata.xlsx";// inserting file location in to
														// getdata method
		ExcelUtility xlutil = new ExcelUtility(filepath);// creating object of xl class
		int totalrows = xlutil.getRowCount("Sheet1");
		int totalcols = xlutil.getCellCount("Sheet1", 1);
		String logindata[][] = new String[totalrows][totalcols];// create two dimention array
		for (int i = 1; i <= totalrows; i++) {
			for (int j = 0; j < totalcols; j++) {
				logindata[i - 1][j] = xlutil.getCellData("Sheet1", i, j);
			}
		}

		return logindata;

	}

}
