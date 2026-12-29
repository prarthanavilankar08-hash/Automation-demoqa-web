package projectautomation;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class orangeHRM {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
         WebDriver driver = new ChromeDriver();
         driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
         Thread.sleep(3000);
         driver.findElement(By.name("username")).sendKeys("Admin");
         Thread.sleep(3000);
         driver.findElement(By.name("password")).sendKeys("admin123");
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//a[@href=\"/web/index.php/pim/viewPimModule\"]")).click();
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("input[placeholder=\"Type for hints...\"]")).sendKeys("prarthana vilankar");
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("input[class=\"oxd-input oxd-input--active\"]")).sendKeys("02813");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//div[@class=\"oxd-select-text oxd-select-text--active\"]")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//div[@role='option' and normalize-space()='Full-Time Contract']")).click();
        Thread.sleep(3000);
        
        
        driver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[3]/div/div[2]/div/div/div[1]")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/header/div[2]/nav/ul/li[3]/a")).click();
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("input[placeholder='First Name']")).sendKeys("prarthana");
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("input[placeholder='Middle Name']")).sendKeys("suhas");
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("input[placeholder='Last Name']")).sendKeys("vilankar");
        Thread.sleep(3000);
        
        File file=new File("C:\\Users\\prart\\OneDrive\\Pictures\\LqMUho.jpg");
        driver.findElement(By.xpath("//input[@type=\"file\"]")).sendKeys(file.getAbsolutePath());
        
        
       


	}

}
