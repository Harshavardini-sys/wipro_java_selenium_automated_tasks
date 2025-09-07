package at2_task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class At2_t7_AllCheckBox {
	public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://itera-qa.azurewebsites.net/home/automation");
        
        List<WebElement> weekdays = driver.findElements(By.xpath("//input[@type='checkbox' and contains(@id,'day')]"));
        
        for (WebElement day : weekdays) {
            if (!day.isSelected()) {
                day.click();
            }
        }
        
        long selectedCount = weekdays.stream().filter(WebElement::isSelected).count();
        
        if (selectedCount == weekdays.size()) {
            System.out.println("PASS - All " + selectedCount + " weekday checkboxes are selected ✅");
        } else {
            System.out.println("FAIL - Only " + selectedCount + " of " + weekdays.size() + " checkboxes are selected ❌");
        }
        
        driver.quit();
    }
}
