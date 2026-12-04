package hcl.selenium;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.locators.RelativeLocator;

class LocatorTest extends BaseTest {
    @Test
    void locatesRequested() {
        WebElement heading = driver.findElement(By.id("title"));
        WebElement firstName = driver.findElement(By.name("fname"));
        WebElement lastName = driver.findElement(By.name("lname"));
        WebElement email = driver.findElement(By.cssSelector("input[type='email']"));
        WebElement female = driver.findElement(By.xpath("//input[@type='radio' and @value='female']"));
        WebElement country = driver.findElement(By.id("country"));
        WebElement terms = driver.findElement(By.cssSelector("input#terms"));
        WebElement documentation = driver.findElement(By.linkText("Selenium Official Page"));
        WebElement partialDocumentation = driver.findElement(By.partialLinkText("Official Page"));
        WebElement headingByTag = driver.findElement(By.tagName("h1"));
        WebElement firstInformationField = driver.findElement(By.className("information"));

        assertEquals("Employee Registration", heading.getText());
        assertEquals("fname", firstName.getAttribute("name"));
        assertEquals("Doe", lastName.getDomProperty("value"));
        assertEquals("email", email.getAttribute("id"));
        assertEquals("female", female.getAttribute("value"));
        assertEquals("country", country.getAttribute("id"));
        assertEquals("terms", terms.getAttribute("id"));
        assertEquals("https://www.selenium.dev/", documentation.getAttribute("href"));
        assertEquals(documentation, partialDocumentation);
        assertEquals(heading, headingByTag);
        assertEquals("fname", firstInformationField.getAttribute("id"));

        var informationFields = driver.findElements(By.className("information"));
        assertEquals(2, informationFields.size());
        // findElement returns only the first match; findElements returns the complete matching list.
        assertEquals("fname", informationFields.get(0).getAttribute("id"));

        WebElement relativeEmail = driver.findElement(
                RelativeLocator.with(By.tagName("input")).below(lastName));
        assertEquals("email", relativeEmail.getAttribute("id"));
    }
}
