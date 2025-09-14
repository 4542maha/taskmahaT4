package task;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


import java.time.Duration;

public class T406 {




    @Test
    void test() {

        // Select Old Style Select Menu using element id
        driver.findElement(By.id("oldSelectMenu"));

        // Print all dropdown options
        Select dropdown = new Select(driver.findElement(By.id("oldSelectMenu")));
        dropdown.getOptions().forEach(option -> System.out.println(option.getText()));

        // Select 'Purple' using index
        dropdown.selectByIndex(4);

        // Select 'Magenta' using visible text
        dropdown.selectByVisibleText("Magenta");

        // Select an option using value
        dropdown.selectByValue("5");



    }

    WebDriver driver;
// Open https://demoqa.com/select-menu

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.get("https://demoqa.com/select-menu");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


    }

    // Close browser
    @AfterEach
    void tearDown() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }



}

