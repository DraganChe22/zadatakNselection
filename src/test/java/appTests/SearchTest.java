package appTests;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import pages.SearchPage;

import java.time.Duration;

public class SearchTest extends BaseTest {

    SearchPage searchPage = new SearchPage(driver, Duration.ofSeconds(10));

    @Test
    public void searchValidfff() {
        searchPage.searchValid();
        Assert.assertTrue(driver.findElement(By.xpath("//*[text()=\"Rezultati pretraživanja za pojam: puma ca pro\"]")).isDisplayed());
    }

    @Test
    public void searchInvalidujjj() {
        searchPage.searchInvalid();
        Assert.assertTrue(driver.findElement(By.xpath("//*[text()=\"Nema proizvoda koji zadovoljavaju zadati kriterijum.\"]")).isDisplayed());
    }
}
