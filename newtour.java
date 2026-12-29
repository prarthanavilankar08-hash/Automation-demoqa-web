package projectautomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class newtour {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/index.php");
		
		driver.findElement(By.cssSelector("input[name=\"userName\"]")).sendKeys("prarthana@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[type=\"password\"]")).sendKeys("prarthana123");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[type=\"submit\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("REGISTER")).click();
        Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[name=\"firstName\"]")).sendKeys("prarthana");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[name=\"lastName\"]")).sendKeys("vilanakr");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name=\"phone\"]")).sendKeys("9022739641");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#userName")).sendKeys("prarthana@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[name=\"address1\"]")).sendKeys("Airoli,Navi Mumbai");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[name=\"city\"]")).sendKeys("Navi Mumbai");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name=\"state\"]")).sendKeys("Maharastra");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name=\"postalCode\"]")).sendKeys("400708");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#email")).sendKeys("prarthana@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[name=\"password\"]")).sendKeys("prarthana123");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[name=\"confirmPassword\"]")).sendKeys("prarthana123");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[name=\"submit\"")).click();
		Thread.sleep(2000);
		
	
	
	
	}

}
