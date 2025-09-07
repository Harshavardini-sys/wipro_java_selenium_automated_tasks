package at2_task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class At2_t9_SwitchRadioButton {

	public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://itera-qa.azurewebsites.net/home/automation");
        
        WebElement male = driver.findElement(By.id("male"));
        WebElement female = driver.findElement(By.id("female"));
        
        male.click();
        System.out.println("Male selected: " + male.isSelected());
        
        female.click();
        System.out.println("Female selected: " + female.isSelected());
        System.out.println("Male selected after switching: " + male.isSelected());
        
        if (female.isSelected() && !male.isSelected()) {
            System.out.println("PASS - Female selected, Male deselected ✅");
        } else {
            System.out.println("FAIL - Radio button switch not working ❌");
        }
        
        driver.quit();
    }
}
