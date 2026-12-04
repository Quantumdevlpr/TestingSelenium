package hcl.selenium;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


class FormControls extends BaseTest {

    @Test
    void controlsRadiosCheckboxesAndRegisterButton() {
        WebElement female = driver.findElement(By.id("female"));
        female.click();

        assertTrue(female.isSelected());
        assertFalse(driver.findElement(By.id("male")).isSelected());
        assertFalse(driver.findElement(By.id("other")).isSelected());
        female.click();
        assertTrue(female.isSelected());
        setCheckbox(driver.findElement(By.id("chk-java")), false);
        setCheckbox(driver.findElement(By.id("chk-selenium")), true);
        setCheckbox(driver.findElement(By.id("chk-sql")), true);

        assertFalse(driver.findElement(By.id("chk-java")).isSelected());
        assertTrue(driver.findElement(By.id("chk-selenium")).isSelected());
        assertTrue(driver.findElement(By.id("chk-sql")).isSelected());
        List<WebElement> interests = driver.findElements(By.name("interest"));

        for (WebElement interest : interests) {
            if (interest.isSelected()) {
                System.out.println(interest.getAttribute("value"));
            }
        }
        WebElement register = driver.findElement(By.id("submitBtn"));
        assertFalse(register.isEnabled());

        setCheckbox(driver.findElement(By.id("terms")), true);
        assertTrue(register.isEnabled());
    }

    void setCheckbox(WebElement box, boolean wanted) {
        if (box.isSelected() != wanted) {
            box.click();
        }
    }
}