package tests;

import Core.BaseTest;
import Core.DriverManager;
import Core.TestListener;
import Pages.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
@Test(groups = {"smoke"})
public class E2E extends BaseTest {
    public void E2EFlow(){
        WebDriver driver = DriverManager.getDriver();
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login(config.getProperty("username"), config.getProperty("password"));

        CreatePage createPage = new CreatePage(driver);
        HomePage homePage = new HomePage(driver);
        DetailGistPage detailGistPage = new DetailGistPage(driver);
        ProfilePage profilePage = new ProfilePage(driver);

        homePage.verifyIsInHomepage();
        homePage.moveToGistPage();
        createPage.verifyIsInCreateGistPage();
        createPage.createGist(config.getProperty("gistDescription"), config.getProperty("fileName"), config.getProperty("gistCode"));
        createPage.verifySuccessCreateGist();
        detailGistPage.updateGist(config.getProperty("descriptionEdit"), config.getProperty("fileNameEdit"), config.getProperty("codeEdit"));
        detailGistPage.verifySuccessUpdateGist();
        detailGistPage.deleteGist();
        detailGistPage.verifySuccessDeleteGist();
        profilePage.getAllGist();
        profilePage.verifySuccesGetAllGist();




    }
}
