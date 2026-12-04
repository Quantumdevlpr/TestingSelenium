package hcl.selenium;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SetupTest extends BaseTest {
    @Test
    void opensThePracticePage() {
        assertEquals("Selenium Practice Form", driver.getTitle());
    }
}
