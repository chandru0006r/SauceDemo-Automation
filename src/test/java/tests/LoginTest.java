package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import pages.LoginPage;
import utils.Base;
import utils.ExcelUtils;
import utils.Reporter;

public class LoginTest extends Base {

	@DataProvider(name = "loginData")
	public Object[][] loginData() {

		String path = "src/test/resources/Data/TestCases.xlsx";

		Object[][] data = ExcelUtils.getExcelData(path, "Sheet1");

		for (Object[] row : data) {
			System.out.println(row[0] + " | " + row[1] + " | " + row[2]);
		}

		return data;
	}

	@Test(dataProvider = "loginData")
	public void testLogin(String username, String password, String expectedResult) {

		ExtentTest test = extReports.createTest("Login Test - " + username);

		try {

			LoginPage login = new LoginPage(driver, test);

			login.validateLogin(username, password);

		} catch (Exception e) {

			Reporter.generateReport(driver, test, com.aventstack.extentreports.Status.FAIL,
					"Login Failed : " + username);

			throw e;
		}
	}
}