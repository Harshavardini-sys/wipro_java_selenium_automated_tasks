package at2_task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class At2_t6_multipleCheckBox {
	public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://itera-qa.azurewebsites.net/home/automation");
        
        WebElement monday = driver.findElement(By.id("monday"));
        if (!monday.isSelected()) {
            monday.click();
        }
        
        if (monday.isSelected()) {
            System.out.println("PASS - Monday checkbox is selected ✅");
        } else {
            System.out.println("FAIL - Monday checkbox is NOT selected ❌");
        }
        
        driver.quit();
    }
}
