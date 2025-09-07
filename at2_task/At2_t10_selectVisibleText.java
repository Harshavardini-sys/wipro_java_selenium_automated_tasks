package at2_task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class At2_t10_selectVisibleText {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));
		
		driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
		
		WebElement dropdown = driver.findElement(By.tagName("select"));
		Select s = new Select(dropdown);
		s.selectByVisibleText("India");

        String selected = s.getFirstSelectedOption().getText();
        
        if (selected.equals("India")) {
            System.out.println("PASS - Selected country is India ✅");
        } else {
            System.out.println("FAIL - Expected India but got " + selected + " ❌");
        }
        
        driver.quit();
	}

}
