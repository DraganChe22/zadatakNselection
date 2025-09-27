package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class LogInPage extends BasePage {

    public  By logInLogoButton = By.xpath("//img[@src=\"https://www.nselection.rs/themes/nselection/web/assets/images/user_black.svg\"]");

    public By buttonUlogujteSe = By.xpath("//a[@href=\"//www.nselection.rs/index.php?mod=customers&op=my_account\"]");

    public By fieldEmail = By.id("email");

    public By fieldPassword = By.id("password");

    public By buttonUlogujteSe2 = By.className("register-form-submit-btn buy-btn fnc-customer-login");


    public LogInPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public void logInValid () {
        click(logInLogoButton);
        click(buttonUlogujteSe);
        driver.findElement(fieldEmail).sendKeys("djoricidragan@gmail.com");
        driver.findElement(fieldPassword).sendKeys("Pumapatike");
        click(buttonUlogujteSe2);
    }

    public void logInInValid () {
        click(logInLogoButton);
        click(buttonUlogujteSe);
        driver.findElement(fieldEmail).sendKeys("dssdricidragan@gmail.com");
        driver.findElement(fieldPassword).sendKeys("sadafaga");
        click(buttonUlogujteSe2);
    }

    public void logInEmptyFields () {
        click(logInLogoButton);
        click(buttonUlogujteSe);
        driver.findElement(fieldEmail).sendKeys("");
        driver.findElement(fieldPassword).sendKeys("");
        click(buttonUlogujteSe2);
    }






}
