package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {

	public static void main(String[] args) throws InterruptedException
	{
		//Opening the browser
		System.setProperty("webdriver.chromedriver", "D:\\Software\\Chrome_driver\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		//Adding implicit wait, it is globally applicable.
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//Navigating to the web page
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		
		//adding username in the username textfield using id locator
		//driver.findElement(By.id("inputUsername")).sendKeys("rahul");//sendKeys used to enter texts in the textfield
		
		//using cssSelector for id to enter texts in textfield. syntax - tagname#id
		driver.findElement(By.cssSelector("input#inputUsername")).sendKeys("Rahul");
		
		//adding password using name locator
		driver.findElement(By.name("inputPassword")).sendKeys("123456");//entered password using name locator
		//we can use this regular expression also for password
		//driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");//this is for cssSelector
		
		//xpath regular expression
		//driver.findElement(By.xpath("//input[contains(@type, 'pass')]")).sendKeys("rahulshettyacademy");
		
		//Clicking on the sign button using class name. If it has 2 or more texts then use anyone but in customise form we have to give entire string
		//driver.findElement(By.className("submit")).click();//using click() to click on the button
		
		//using cssSelector for classname to click the submit button. syntax tagname.classname
		driver.findElement(By.cssSelector("button.submit")).click();
		
		//Adding delay using Thread.sleep
		
		//Thread.sleep(4000);
		
		//getting the error message after incorrect credentials using getText() method
		String errormsg = driver.findElement(By.cssSelector("p.error")).getText();
		System.out.println(errormsg);
		
		//Login with valid credentials
		//username
		
		driver.findElement(By.id("inputUsername")).sendKeys("rahul");//sendKeys used to enter texts in the textfield
		
		//correct password
		driver.findElement(By.xpath("//input[contains(@type, 'pass')]")).sendKeys("rahulshettyacademy");
		
		//clicking the checkbox
		
		driver.findElement(By.xpath("//input[@id='chkboxOne']")).click();
		
		Thread.sleep(10000);
		
		driver.findElement(By.xpath("//input[@id='chkboxTwo']")).click();
		
		//login button click
		driver.findElement(By.className("submit")).click();//using click() to click on the button
		
		 //System.out.println(driver.findElement(By.tagName("p")).getText()); 

	}

}
