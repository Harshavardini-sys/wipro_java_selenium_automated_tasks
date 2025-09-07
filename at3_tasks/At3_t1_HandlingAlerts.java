package at3_tasks;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class At3_t1_HandlingAlerts {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.manage().window().maximize();
		
		try {
			//click alert
			d.get("https://the-internet.herokuapp.com/javascript_alerts");
			d.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[1]/button")).click();
			d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			Alert a1 = d.switchTo().alert();
			a1.accept();
			
			String res1 = d.findElement(By.tagName("Body")).getText();
			if(res1.contains("You successfully clicked an alert"))
				System.out.println("Task1 passed");
			else {
				System.out.println("Task1 Failed");
			}
			
			//jsConfirm
			d.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/button")).click();
			d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			Alert a2 = d.switchTo().alert();
			a2.dismiss();
			
			String res2 = d.findElement(By.tagName("Body")).getText();
			if(res2.contains("You clicked: Cancel"))
				System.out.println("Task2 passed");
			else {
				System.out.println("Task2 Failed");
			}
			
			//jsPrompt
			d.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/button")).click();
			d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
						Alert a3 = d.switchTo().alert();
						a3.sendKeys("harsha");
						a3.accept();
						
						String res3 = d.findElement(By.tagName("Body")).getText();
						if(res3.contains("You entered: harsha"))
							System.out.println("Task3 passed");
						else {
							System.out.println("Task3 Failed");
						}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			d.quit();
		}
	}
}
