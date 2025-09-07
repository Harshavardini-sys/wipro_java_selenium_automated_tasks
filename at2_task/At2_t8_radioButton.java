package at2_task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class At2_t8_radioButton {

	public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://itera-qa.azurewebsites.net/home/automation");
        
        WebElement female = driver.findElement(By.id("female"));
        if (!female.isSelected()) {
            female.click();
        }
        
        if (female.isSelected()) {
            System.out.println("PASS - Female radio button is selected ✅");
        } else {
            System.out.println("FAIL - Female radio button is NOT selected ❌");
        }
        
        driver.quit();
    }
}
