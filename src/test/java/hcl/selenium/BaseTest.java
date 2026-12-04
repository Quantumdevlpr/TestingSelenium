	package hcl.selenium;

import java.net.URL;
import java.nio.file.Path;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

abstract class BaseTest {
    protected WebDriver driver;

    @BeforeEach
    void startChromeAndOpenPracticePage() throws Exception {
        driver = new ChromeDriver();
        URL page = getClass().getClassLoader().getResource("practice.html");
        if (page == null) {
            throw new IllegalStateException("practice.html was not found in src/test/resources");
        }
        driver.get(Path.of(page.toURI()).toUri().toString());
    }

    @AfterEach
    void quitChrome() {
        if (driver != null) {
            driver.quit();
        }
    }
}
