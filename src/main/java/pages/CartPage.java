package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class CartPage extends BasePage{

    public By selectSize = By.xpath("//input[@data-size=\"44.5\"]");

    public By dodajUKorpu = By.className("buy-btn fnc-cart-btn  ");



    public CartPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public void dodavanjeUKorpu () {
        click(selectSize);
        click(dodajUKorpu);
    }

















}
