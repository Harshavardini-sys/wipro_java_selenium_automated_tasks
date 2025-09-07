package at2_task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class At2_t12_DropdownOptions {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");

        WebElement countryDropdown = driver.findElement(By.tagName("select"));
        Select select = new Select(countryDropdown);

        List<WebElement> allOptions = select.getOptions();
        System.out.println("Total countries: " + allOptions.size());

        for (WebElement option : allOptions) {
            System.out.println(option.getText());
        }

        if (allOptions.size() > 0) {
            System.out.println("PASS - Dropdown list printed successfully ✅");
        } else {
            System.out.println("FAIL - No options found ❌");
        }

        driver.quit();
    }
}
