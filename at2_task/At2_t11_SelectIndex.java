package at2_task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class At2_t11_SelectIndex {

	
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
        
        WebElement countryDropdown = driver.findElement(By.tagName("select"));
        Select select = new Select(countryDropdown);

        // Select by index (5th option → index 4 since it starts at 0)
        select.selectByIndex(4);
        String selectedIndex = select.getFirstSelectedOption().getText();
        System.out.println("Selected by index: " + selectedIndex);

        // Select by value ("USA")
        select.selectByValue("USA");
        String selectedValue = select.getFirstSelectedOption().getText();
        System.out.println("Selected by value: " + selectedValue);

        if (selectedIndex.length() > 0) {
            System.out.println("PASS - Index selection worked ✅");
        } else {
            System.out.println("FAIL - Index selection failed ❌");
        }

        if (selectedValue.equals("United States of America")) {
            System.out.println("PASS - Value selection worked ✅");
        } else {
            System.out.println("FAIL - Expected United States of America but got " + selectedValue + " ❌");
        }

        driver.quit();
    }
}
