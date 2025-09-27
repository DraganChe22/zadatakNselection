package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class SearchPage extends BasePage {

    public By searchField = By.id("search_field");

    public By searchButton = By.id("search_btn");




    public SearchPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public void searchValid () {
        driver.findElement(searchField).sendKeys("puma ca pro");
        click(searchButton);
    }

    public void searchInvalid () {
        driver.findElement(searchField).sendKeys("jhgvfcdddc");
        click(searchButton);

    }
























}
