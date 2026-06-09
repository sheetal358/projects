package com.instagram.locators;

import java.io.IOException;

import com.instagram.utils.ReadConfigureProperty;
import com.instagram.utils.ReadExcel;

public class Locator {
	//to get the property file data
	public static String getPropertyData(String element){
		String data = ReadConfigureProperty.fileProperties(element);
		return data;
	}
	
	//to get the excel file data
	public static String getExcelData(int i, int j,int k) throws IOException {
		//i - row, j - column, k - sheet number
		String data = ReadExcel.readExcel(i, j, k);
		return data;
	}
}
