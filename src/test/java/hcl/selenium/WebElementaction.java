package hcl.selenium;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.InvalidElementStateException;
import org.openqa.selenium.WebElement;

class WebElementactions extends BaseTest {

    @Test
    void exercisesTextEntryReadingAndClear() {
        WebElement heading = driver.findElement(By.id("title"));
        WebElement firstName = driver.findElement(By.id("fname"));
        WebElement lastName = driver.findElement(By.id("lname"));
        firstName.sendKeys("Jane");
        assertEquals("Jane", firstName.getAttribute("value"));
        assertEquals("Employee Registration", heading.getText());
        assertEquals("", firstName.getText());
        assertEquals("First name", firstName.getAttribute("placeholder"));
        assertEquals("Doe", lastName.getAttribute("value"));
        lastName.clear();
        assertEquals("", lastName.getAttribute("value"));
        lastName.sendKeys("Smith");
        assertEquals("Smith", lastName.getAttribute("value"));
        assertThrows(InvalidElementStateException.class, heading::clear);
    }
}