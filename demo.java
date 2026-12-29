package demoproject;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class demo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		 driver.get("https://demoqa.com/");
		 Thread.sleep(3000);
		 
		 driver.findElement(By.xpath("//a[@href=\"/elements\"]")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.linkText("Text Box")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.id("userName")).sendKeys("prarthana suhas vilankar");
		 Thread.sleep(3000);
		 driver.findElement(By.id("userEmail")).sendKeys("prarthana08@gmail.com");
		 Thread.sleep(3000);
		 driver.findElement(By.id("currentAddress")).sendKeys("Airoli,navi mumbai");
		 Thread.sleep(3000);
		 driver.findElement(By.id("permanentAddress")).sendKeys("Airoli,navi mumbai");
		 Thread.sleep(3000);
		 driver.findElement(By.id("submit")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.linkText("Links")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.linkText("Home")).click();
		 Thread.sleep(3000);
		 
		 Set<String> childidSet=driver.getWindowHandles();
			Iterator<String> it=childidSet.iterator();
			String parent=it.next();
			String child=it.next();
			driver.switchTo().window(parent);
			Thread.sleep(2000);
		
		 driver.findElement(By.linkText("Created")).click();
		 Thread.sleep(3000);
		 driver.switchTo().window(child);
		 Thread.sleep(3000);
		 driver.findElement(By.xpath("//a[@href=\"/alertsWindows\"]")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.linkText("Browser Windows")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.id("tabButton")).click();
		 Thread.sleep(3000);
		 driver.switchTo().window(child);
		 driver.findElement(By.xpath("//a[@href=\"/alerts\"]")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.id("alertButton")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		Thread.sleep(3000);
		driver.switchTo().newWindow(WindowType.WINDOW);
		 Thread.sleep(2000);
		 driver.get("https://demoqa.com/");
		 driver.findElement(By.linkText("Widgets")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.linkText("Slider"));
		 Thread.sleep(3000);
		 driver.get("https://demoqa.com/slider");

	        Thread.sleep(2000);

	     
	        WebElement slide = driver.findElement(
	            By.xpath("//input[@type='range']")
	        );

	       
	        Actions action = new Actions(driver);

	       
	        action.clickAndHold(slide)
	              .moveByOffset(75, 0)
	              .release()
	              .perform();

	        Thread.sleep(2000);

	        
	        String value = slide.getAttribute("value");

	        System.out.println("Slider Value: " + value);
	        Thread.sleep(3000);
	        driver.findElement(By.linkText("Menu")).click();
	        Thread.sleep(3000);
	        Thread.sleep(3000);

	        // Hover on Main Item 2
	        WebElement mainitem2 = driver.findElement(
	                By.linkText("Main Item 2"));

	        action.moveToElement(mainitem2).perform();

	        Thread.sleep(3000);

	        // Hover on SUB SUB LIST
	        WebElement sublist = driver.findElement(
	                By.linkText("SUB SUB LIST »"));

	        action.moveToElement(sublist).perform();

	        Thread.sleep(3000);

	        // Click on Sub Sub Item 1
	        driver.findElement(By.linkText("Sub Sub Item 1")).click();

	        Thread.sleep(2000);
	        driver.findElement(By.linkText("Date Picker")).click();
	       	Thread.sleep(3000);
	        driver.findElement(By.id("datePickerMonthYearInput")).sendKeys("09/28/2005");
	     	Thread.sleep(3000);
	        driver.findElement(By.linkText("Tool Tips")).click();
	        Thread.sleep(3000);
	        JavascriptExecutor js2= (JavascriptExecutor) driver;
			js2.executeScript("window.scrollBy(0,1000)");
			Thread.sleep(3000);
			
			driver.findElement(By.linkText("Tool Tips")).click();
			//Thread.sleep(3000);
			JavascriptExecutor js3= (JavascriptExecutor) driver;
			js3.executeScript("window.scrollBy(0,-1000)");
			Thread.sleep(3000);
			//driver.findElement(By.linkText("Tool Tips")).click();
			//Thread.sleep(3000);
			WebElement tooltip=driver.findElement(By.id("toolTipButton"));
			
			Actions action3=new Actions(driver);
			
			action3.moveToElement(tooltip).perform();
			Thread.sleep(3000);

	}

}
