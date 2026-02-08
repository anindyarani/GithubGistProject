package Pages;

import Core.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class DetailGistPage extends BasePage {
    private static final Logger log = LogManager.getLogger(DetailGistPage.class);

    public DetailGistPage(WebDriver driver) {super(driver);}

    @FindBy(xpath = "(//a[contains(@href, '/edit')])[2]")
    private WebElement editGistButton;

    @FindBy(xpath = "//button[contains(@class, 'Button--danger')][contains(., 'Delete')]")
    private WebElement deleteGistButton;

    @FindBy(xpath = "//h1[contains(., 'Editing')]")
    private WebElement titleUpdate;

    @FindBy(name = "gist[description]")
    private WebElement gistDescriptionUpdate;

    @FindBy(xpath = "(//input[@name='gist[contents][][name]'])[2]")
    private WebElement fileNameTextUpdate;

    @FindBy(className = "CodeMirror-code")
    private WebElement gistCodeUpdatde;

    @FindBy(xpath = "//button[contains(@class, 'btn-primary')][contains(., 'Update')]")
    private WebElement updateGistSubmitButton;

    @FindBy (xpath = "//a[contains(@href, '/revisions')]//span[contains(@class, 'Counter')]")
    private WebElement revisionCounter;

    @FindBy (xpath = "//*[contains(text(), \"Gist deleted successfully\")]")
    private WebElement deleteMessage;

    private int initialRevisionCount;



    public void updateGist(String descriptionEdit, String fileNameEdit, String codeEdit ){
        waitForElementToBeVisible(revisionCounter);
        this.initialRevisionCount = Integer.parseInt(revisionCounter.getText().trim());
        waitForElementToBeClickable(editGistButton);
        editGistButton.click();
        waitForElementToBeVisible(gistDescriptionUpdate);
        gistDescriptionUpdate.clear();
        gistDescriptionUpdate.sendKeys(descriptionEdit);
        waitForElementToBeVisible(fileNameTextUpdate);
        fileNameTextUpdate.clear();
        fileNameTextUpdate.sendKeys(fileNameEdit);
        waitForElementToBeVisible(gistCodeUpdatde);
        gistCodeUpdatde.click(); // Fokus ke editor
        gistCodeUpdatde.sendKeys(Keys.chord(Keys.CONTROL, "a")); // Select All
        gistCodeUpdatde.sendKeys(Keys.BACK_SPACE); // Hapus semua
        gistCodeUpdatde.sendKeys(codeEdit);
        waitForElementToBeClickable(updateGistSubmitButton);
        updateGistSubmitButton.click();
    }

    public void verifySuccessUpdateGist(){
        // 4. Ambil nilai counter setelah update
        waitForElementToBeVisible(revisionCounter);
        int updatedRevisionCount = Integer.parseInt(revisionCounter.getText().trim());

        // 5. Assertion: Pastikan bertambah 1
        Assert.assertEquals(updatedRevisionCount, initialRevisionCount + 1,
                "Failed update: The revision count is not increasing!");
    }


    public void deleteGist() {
        // 1. Klik tombol Delete
        waitForElementToBeClickable(deleteGistButton);
        deleteGistButton.click();

        // 2. Tunggu hingga alert muncul
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());

        // 3. Pindah fokus ke alert dan klik "OK"
        org.openqa.selenium.Alert alert = driver.switchTo().alert();

        alert.accept(); // Ini untuk menekan tombol "OK"
        // Gunakan alert.dismiss(); jika ingin menekan "Cancel"
    }

    public void verifySuccessDeleteGist(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(deleteMessage));

        // Melakukan Assertion
        Assert.assertTrue(deleteMessage.isDisplayed(),
                " Delete Message Is Not Display : Failed Delete Gist");
    }



}
