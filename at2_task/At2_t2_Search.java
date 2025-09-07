package at2_task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class At2_t2_Search {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.gecko.driver", "geckodriver.exe");
		
		WebDriver driver=new ChromeDriver();
		try {
		driver.get("https://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));

        WebElement Search = driver.findElement(By.id("APjFqb"));
        Search.sendKeys("Selenium WebDriver");
        Search.submit();
        

        WebElement res = driver.findElement(By.xpath("//*[@id=\"result-stats\"]"));
        System.out.println("Search results : " + res.getText());
        
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
        driver.quit();
		}
	}

}
