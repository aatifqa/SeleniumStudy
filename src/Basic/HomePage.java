package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class HomePage {

	public static void main(String[] args) throws InterruptedException {
		
				String hmMsg;
				//Opening the browser
				//System.setProperty("webdriver.chromedriver", "D:\\Software\\Chrome_driver\\chromedriver.exe");

				WebDriver driver = new ChromeDriver();
				
				//Adding implicit wait, it is globally applicable.
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				
				//Navigating to the web page
				driver.get("https://rahulshettyacademy.com/locatorspractice/");
				
				//Login with valid credentials
				//username
				
				driver.findElement(By.id("inputUsername")).sendKeys("rahul");//sendKeys used to enter texts in the textfield
				
				//correct password
				driver.findElement(By.xpath("//input[contains(@type, 'pass')]")).sendKeys("rahulshettyacademy");
				
				//clicking the checkbox
				
				driver.findElement(By.xpath("//input[@id='chkboxOne']")).click();
				
				driver.findElement(By.xpath("//input[@id='chkboxTwo']")).click();
				
				//Thread.sleep(5000);
				
				//login button click
				driver.findElement(By.className("submit")).click();//using click() to click on the button
				
				Thread.sleep(5000);
				//Validating home page successful msg
				
				//using tagname locator
				
				hmMsg = driver.findElement(By.tagName("p")).getText(); 
				
				System.out.println(hmMsg);
				
				Assert.assertEquals(hmMsg, "You are successfully logged in.");
				
				//clicking the logout
				//using texts on button
				
				driver.findElement(By.xpath("//*[text()='Log Out']")).click();
				
				

	}

}
