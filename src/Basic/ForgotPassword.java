package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ForgotPassword {

	public static void main(String[] args) {
		//Opening the browser
				System.setProperty("webdriver.chromedriver", "D:\\Software\\Chrome_driver\\chromedriver.exe");
				WebDriver driver = new ChromeDriver();
				
				//Adding implicit wait, it is globally applicable.
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				
				//Navigating to the web page
				driver.get("https://rahulshettyacademy.com/locatorspractice/");
				
				//clicking on the forgot password link using linktext locator. It is used where anchor 'a' tag is there
				driver.findElement(By.linkText("Forgot your password?")).click();
				
				//Filling the forms using xpath
				
				
				//Name field
				driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Md Aatif Javed");
				
				//Using index method in xpath, this is used where tags have common value.
				
				
				//driver.findElement(By.xpath("//input[@type='text'][1]")).sendKeys("Md Aatif Javed");
				
				//index method in cssSelector
				
				//driver.findElement(By.cssSelector("input[type='text']:nth-child(2)")).sendKeys("Md Aatif Javed");
				
				//Email field
				driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("aatifjaved@yahoo.com");
				
				//Mobile number field
				driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("8384063842");
				driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).clear();//.clear() method is used to clear the text field
				
				//used parent to child xpath. form is parent & starts with // and after that single/ is used & index because same value is there for all tagname
				driver.findElement(By.xpath("//form/input[3]")).sendKeys("9584776754");
				
				//Filling the forms using cssSelector
				
				//Name field
				/*driver.findElement(By.cssSelector("input[placeholder='Name']")).sendKeys("Md Aatif Javed");
				
				//Email field
				driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("aatifjaved@yahoo.com");
				
				//Mobile Number field
				driver.findElement(By.cssSelector("input[placeholder='Phone Number']")).sendKeys("8384063842");*/
				
				//clicking on the reset button
				
				driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
				
				//getting the text we received after clicking the reset button
				
				//using regular expression for the locator
				String creds = driver.findElement(By.cssSelector(".infoMsg")).getText();
				System.out.println(creds);
	}

}
