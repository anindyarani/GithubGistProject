package Pages;

import Core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver) {super(driver);}

    @FindBy(xpath = "//span[contains(text(), 'New gist')]")
    private WebElement newGistMenu;

    @FindBy(xpath = "(//div[@data-testid=\"top-bar-actions\"]//button[@type=\"button\"])[2]")
    private WebElement dropdownMenu;

    @FindBy (xpath = "//h2[text()='Home']")
    private WebElement homepageTitle;

    public void moveToGistPage(){
        waitForElementToBeClickable(dropdownMenu);
        dropdownMenu.click();
        waitForElementToBeClickable(newGistMenu);
        newGistMenu.click();
    }

    public void verifyIsInHomepage(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(homepageTitle));

        // Melakukan Assertion
        Assert.assertTrue(homepageTitle.isDisplayed(),
                "Homepage Title Is Not Display : Failed Login");
    }

}
