package projectautomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwagLabs {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		Thread.sleep(2000);
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id=\"add-to-cart-sauce-labs-backpack\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class=\"shopping_cart_badge\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id=\"checkout\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@aria-label=\"First Name\"]")).sendKeys("prarthana");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@aria-label=\"Last Name\"]")).sendKeys("vilankar");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@aria-label=\"Zip/Postal Code\"]")).sendKeys("415712");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id=\"continue\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id=\"finish\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id=\"back-to-products\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id=\"react-burger-menu-btn\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@id=\"logout_sidebar_link\"]")).click();
		Thread.sleep(2000);
		
		
		
		

	}

}
