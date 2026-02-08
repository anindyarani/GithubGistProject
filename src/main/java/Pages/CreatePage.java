package Pages;

import Core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class CreatePage extends BasePage {
    public CreatePage(WebDriver driver) {super(driver);}


    @FindBy(xpath = "//input[@name=\"gist[description]\"]")
    private WebElement gistDescriptionTextField;

    @FindBy(name = "gist[contents][][name]")
    private WebElement fileNameTextField;

    @FindBy(className = "CodeMirror-code")
    private WebElement gistCodeTextField;

    @FindBy(css = "button[type='submit'].btn-primary")
    private WebElement createGistButton;

    @FindBy (xpath = "//form[@id='new_gist']")
    private WebElement formData;

    @FindBy (xpath = "//div[contains(@class, 'note') and contains(text(), 'Created')]")
    private WebElement createdText;

    public void createGist(String gistDescription, String fileName, String gistCode){

        waitForElementToBeVisible(gistDescriptionTextField);
        gistDescriptionTextField.sendKeys(gistDescription);
        waitForElementToBeVisible(fileNameTextField);
        fileNameTextField.sendKeys(fileName);
        waitForElementToBeVisible(gistCodeTextField);
        gistCodeTextField.sendKeys(gistCode);
        waitForElementToBeClickable(createGistButton);
        createGistButton.click();
    }

    public void verifyIsInCreateGistPage(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(formData));

        // Melakukan Assertion
        Assert.assertTrue(formData.isDisplayed(),
                "Logo Is Not Display : Not In The Create Gist Page");
    }

    public void verifySuccessCreateGist(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(createdText));

        // Melakukan Assertion
        Assert.assertTrue(createdText.isDisplayed(),
                " 'Created' Word Is Not Display : Failed Create Gist");
    }

}
