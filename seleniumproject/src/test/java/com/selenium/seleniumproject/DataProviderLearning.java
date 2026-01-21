package com.selenium.seleniumproject;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
public class DataProviderLearning {
	
	@DataProvider(name="login")
	public Object[][] loginData(){
		Object[][] login = {{"Saquib","Saquib007"},{"Karim","Karim007"},{"Saquibkarim","Saquibkarim007"}};
		return login;
	}
	
	@Test(dataProvider="login")
	public void Test(String userName,String password) {
		
		System.out.println("username : " + userName +"\n" + "password : " + password );
		
	}

}
