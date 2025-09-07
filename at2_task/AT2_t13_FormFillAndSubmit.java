package at2_task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AT2_t13_FormFillAndSubmit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));
		
		driver.get("https://www.techlistic.com/p/selenium-practice-form.html");
		
		//firstName
		WebElement fname = driver.findElement(By.name("firstname"));
		fname.sendKeys("Alex");
		
		//lastName
		WebElement lname = driver.findElement(By.name("lastname"));
		lname.sendKeys("Adams");
		
		//gender
		WebElement gender = driver.findElement(By.id("sex-0"));
		if(!gender.isSelected()) gender.click();
		
		//experience
		WebElement exp = driver.findElement(By.id("exp-0"));
		if(!exp.isSelected()) exp.click();
		
		//date
        driver.findElement(By.id("datepicker")).sendKeys("16-08-2025");
		
        //profession
		WebElement prof = driver.findElement(By.id("profession-1"));
		if(!prof.isSelected()) prof.click();
		
		//Automation tool
		WebElement tool = driver.findElement(By.id("tool-2"));
		if(!tool.isSelected()) tool.click();
		
		//continent
		WebElement dropD = driver.findElement(By.id("continents"));
		Select s = new Select(dropD);
		s.selectByVisibleText("Asia");
		
		//command
		WebElement dropdown = driver.findElement(By.id("selenium_commands"));
        dropdown.findElement(By.xpath("//option[. = 'Browser Commands']")).click();
        
        //submit
        WebElement submit = driver.findElement(By.id("submit"));
        submit.click();
        
        driver.quit();
	}

}
