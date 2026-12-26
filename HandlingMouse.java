package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouse {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		
		WebElement prime=driver.findElement(By.xpath("//span[text()='Prime']"));
		Thread.sleep(3000);
		Actions act=new Actions(driver);
	
		act.moveToElement(prime).perform();
		Thread.sleep(8000);
		WebElement joinprime=driver.findElement(By.xpath("//a[text()='Join Prime Now']"));
		Thread.sleep(5000);
		act.moveToElement(joinprime).perform();
		act.click(joinprime).perform();
		Thread.sleep(3000);
		act.scrollByAmount(0,1000).perform();
		Thread.sleep(3000);
		WebElement ind=driver.findElement(By.id("icp-touch-link-country"));
		act.scrollToElement(ind).perform();
		Thread.sleep(5000);
		
		driver.quit();

	}

}
