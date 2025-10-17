package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBoxTutor {

	public static void main(String[] args) {
		System.setProperty("webdriver.chromedriver", "D:\\Software\\Chrome_driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//maximized the window
		driver.manage().window().maximize();
		
		//navigating to url
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		//getting the total count of checkbox
		int countCheckbox = driver.findElements(By.xpath("//input[@type='checkbox']")).size();
		System.out.println(countCheckbox);
		
		
		//checking that, checkbox is not selected.
		
		boolean status1 = driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected();
		
		System.out.println(status1);
		
		// checking the checkbox is selected or not
		
		driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).click();//using the regular expression
		
		//checking that, checkbox is selected
		boolean status2 = driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected();
		System.out.println(status2);

	}

}
