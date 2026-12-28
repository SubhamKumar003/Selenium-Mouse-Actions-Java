package ActionsClass;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseActions_RightClick {

	public static void main(String[] args) throws InterruptedException {
		// Launching the browser
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https:/demo.guru99.com/test/simple_context_menu.html");
		WebElement rightClick=driver.findElement(By.xpath("//span[text()='right click me']"));
		//creating Actions class obj
		Actions act=new Actions(driver);
		act.contextClick(rightClick).perform();
		Thread.sleep(3000);
		driver.navigate().refresh();
		WebElement doubleclick=driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		act.doubleClick(doubleclick).perform();
		Thread.sleep(10000);
		
		driver.quit();

	}

}
