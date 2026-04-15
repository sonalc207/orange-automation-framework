package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginTest extends BaseTest{

	@Test
	public void verifyLogin() throws InterruptedException {
		
	LoginPage login = new LoginPage(driver);	
	login.login("Admin", "admin123");
	
	DashboardPage dashboard = new DashboardPage(driver);

    Assert.assertTrue(dashboard.isDashboardVisible(), "Login failed");	
	}
	
}
