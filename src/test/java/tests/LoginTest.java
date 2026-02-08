package tests;

import Core.BaseTest;
import Core.DriverManager;
import Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {
    @Test(groups = {"smoke"})
    public void loginTest(){
        WebDriver driver = DriverManager.getDriver();
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login(config.getProperty("username"), config.getProperty("password"));


    }
}
