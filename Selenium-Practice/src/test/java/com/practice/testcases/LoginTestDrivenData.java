package com.practice.testcases;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.practice.pages.BaseTest;
import com.practice.pages.LoginPage;
import com.practice.utility.ReadExcelFile;

public class LoginTestDrivenData extends BaseTest{
	String fileName = System.getProperty("user.dir")+"\\TestData\\TestData.xlsx";
	
	@Test(priority=1 , dataProvider="LoginDataProvider")
	public void verifyLogin(String username, String password) {
		LoginPage lp = new LoginPage(driver);
		
		lp.loginPortal(username, password);
		
		lp.logout();
	}
	
	@DataProvider(name="LoginDataProvider")
	public String[][] loginDataProvider(){
		int totalRow= ReadExcelFile.getRowCount(fileName, "TestData");
		int totalColumn=  ReadExcelFile.getColumnCount(fileName, "TestData");
		
		String data[][] = new String[totalRow-1][totalColumn];
		for(int i=1;i<totalRow;i++) {  //0-row for heading
			for(int j=0;j<totalColumn;j++) {
				data[i-1][j]= ReadExcelFile.getCellValue(fileName, "TestData", i, j);
			}
		}
		return data;
		
		
	}

}
