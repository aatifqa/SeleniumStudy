package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownTutor {

	public static void main(String[] args)
	{
		//Invoking the browser
		System.setProperty("webdriver.chromedriver", "D:\\Software\\Chrome_driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//maximized the window
		driver.manage().window().maximize();
		
		//navigating to url
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		//static dropdown
		
		WebElement dropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		
		Select currDrop = new Select(dropdown);
		
		//Selecting option by index
		currDrop.selectByIndex(1);
		String op1 = currDrop.getFirstSelectedOption().getText();
		
		
		//selecting option by visible text
		currDrop.selectByVisibleText("AED");
		
		String op2 = currDrop.getFirstSelectedOption().getText();// getFirstSelectedOption() is used to get the text which is currently selected in the dropdown
		
		//selecting option by value
		currDrop.selectByValue("USD");
		String op3 = currDrop.getFirstSelectedOption().getText();
		
		
		System.out.println(op1);
		System.out.println(op2);
		System.out.println(op3);
		
		
		
		
		
			
	}

}
