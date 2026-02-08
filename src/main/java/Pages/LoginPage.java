package Pages;

import Core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {super(driver);}

    @FindBy ( id = "login_field")
    private WebElement usernameTextField;

    @FindBy (id = "password")
    private WebElement passwordTextField;

    @FindBy(name = "commit")
    private WebElement loginButton;

    public void login(String username, String password){
        waitForElementToBeVisible(usernameTextField);
        usernameTextField.sendKeys(username);
        waitForElementToBeVisible(passwordTextField);
        passwordTextField.sendKeys(password);
        waitForElementToBeClickable(loginButton);
        loginButton.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(180));
    }
}
