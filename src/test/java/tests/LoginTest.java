package tests;
import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	@Test
	public void validLoginTest() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standaed_user","secret_sause");
	}
	
	

}
