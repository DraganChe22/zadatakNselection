package appTests;

import org.junit.Test;
import pages.LogInPage;

import java.time.Duration;

public class LogInTest extends BaseTest{


    LogInPage logInPage = new LogInPage(driver, Duration.ofSeconds(10));

    @Test
    public void loginValid () {
        logInPage.logInValid();
    }
}
