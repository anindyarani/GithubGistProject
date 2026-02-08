package Pages;

import Core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class ProfilePage extends BasePage {
    public ProfilePage(WebDriver driver) {super(driver);}

    @FindBy (xpath = "//span[text()='All gists']/parent::a")
    private WebElement allGistTab;

    @FindBy (xpath = "//div[contains(@class, 'gist-snippet')]")
    private WebElement gistPreview;

    public void getAllGist(){
        waitForElementToBeVisible(allGistTab);
        allGistTab.click();
    }

    public void verifySuccesGetAllGist(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(gistPreview));

        // Melakukan Assertion
        Assert.assertTrue(gistPreview.isDisplayed(),
                "List Gist Is Not Display : Failed Get All Gist");

    }
}
