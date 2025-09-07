package at3_tasks;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class At3_t2_DatePicker {

	public static void main(String[] args) {
		
		WebDriver d = new ChromeDriver();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.manage().window().maximize();
		
		try {
			d.get("https://jqueryui.com/datepicker/");
			
			
			//Switching to iFrame
			d.switchTo().frame(d.findElement(By.className("demo-frame")));
			WebElement input = d.findElement(By.xpath("//*[@id=\"datepicker\"]"));
			DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MM/dd/yyyy");
			
			//15th day 
			LocalDate ld = LocalDate.now();
			LocalDate exp = LocalDate.of(ld.getYear(),ld.getMonth(),15);
			input.click();
			d.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[3]/td[6]/a")).click();
			String act = input.getAttribute("value");
			if(act.equals(exp.format(fmt)))
				System.out.println("Task1 passed");
			else {
				System.out.println("Task1 failed");
			}
			
		 
		 
		}catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			//d.quit();
		}
		
	}
}
