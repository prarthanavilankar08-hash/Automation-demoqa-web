package Annotation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class demoqaproject {
	
	WebDriver driver;

    @BeforeClass
    public void browser() {

        System.out.println("Open Chrome browser");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void demoa() {

        System.out.println("Open DemoQA website");

        driver.get("https://demoqa.com/");
    }

    @Test(priority = 1)
    public void textbox() {

        driver.findElement(By.linkText("Elements")).click();

        driver.findElement(By.linkText("Text Box")).click();

        driver.findElement(By.id("userName")).sendKeys("prarthana suhas vilankar");

        driver.findElement(By.id("userEmail")).sendKeys("prarthana08@gmail.com");

        driver.findElement(By.id("currentAddress")).sendKeys("at post dapoli");

                driver.findElement(By.id("permanentAddress")).sendKeys("at post dapoli");

        driver.findElement(By.id("submit")).click();
    }

    @Test(priority = 2)
    public void button() throws InterruptedException {

        driver.findElement(By.linkText("Elements")).click();

        driver.findElement(By.linkText("Buttons")).click();
        Actions action=new Actions(driver);
        WebElement dbclick=driver.findElement(By.id("doubleClickBtn"));
        Thread.sleep(2000);

        action.doubleClick(dbclick).perform();
        Thread.sleep(2000);
        
        WebElement rightclick=driver.findElement(By.id("rightClickBtn"));
        Thread.sleep(2000);

        action.contextClick(rightclick).perform();

        // Perform Button Action
    }

    @Test(priority = 3)
    public void checkbox() {

        driver.findElement(By.linkText("Elements")).click();

        driver.findElement(By.linkText("Check Box")).click();
        driver.findElement(By.xpath("//span[text()='Home']")).click();

        // Checkbox handling
    }

    @Test(priority = 4)
    public void radiobutton() {

        driver.findElement(By.linkText("Elements")).click();

        driver.findElement(By.linkText("Radio Button")).click();

        // Radio Button handling
    }

    @Test(priority = 5)
    public void link() {

        driver.findElement(By.linkText("Elements")).click();

        driver.findElement(By.linkText("Links")).click();

        // Link handling
    }

    @Test(priority = 6)
    public void uploadfile() {

        driver.findElement(By.linkText("Elements")).click();

        driver.findElement(By.linkText("Upload and Download")).click();

        // Upload and Download File
    }

    @AfterMethod
    public void back() {

        System.out.println("Test case completed");
    }

    @AfterClass
    public void close() {

        System.out.println("Close Chrome browser");

        driver.quit();
    }
}



