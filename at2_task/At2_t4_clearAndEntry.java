package at2_task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class At2_t4_clearAndEntry {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));
		
		driver.get("https://www.w3schools.com/html/html_forms.asp");
		
		WebElement fname = driver.findElement(By.name("fname"));
		fname.clear();
		fname.sendKeys("Alex");
		fname.clear();
		fname.sendKeys("Alan");
		
		WebElement lname = driver.findElement(By.name("lname"));
		lname.clear();
		lname.sendKeys("Adams");
		
		driver.findElement(By.xpath("//*[@id=\"main\"]/div[3]/div/form/input[3]")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
		
		String exp = driver.getTitle();
		String act = "Forms action page";
		
		if(exp.equals(act)) {
			System.out.println("pass");
		}
		else {
			System.out.println("fail");
		}
		
		driver.quit();
		
	}

}
