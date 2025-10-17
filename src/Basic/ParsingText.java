package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ParsingText {

	public static void main(String[] args) throws InterruptedException {
		//System.setProperty("webdriver.chromedriver", "D:\\Software\\Chrome_driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
				
		
		//Adding implicit wait, it is globally applicable.
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String password = getPassword(driver);
		
		//maximizing the window
		driver.manage().window().maximize();
		
		//Navigating to the web page
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		
		
		
		//Filling the forms using xpath
		
		
		//Name field
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Md Aatif Javed");
		
		//Using index method in xpath, this is used where tags have common value.
		
		//Login with valid credentials
		//username
		
		driver.findElement(By.id("inputUsername")).sendKeys("rahul");//sendKeys used to enter texts in the textfield
		
		//correct password
		driver.findElement(By.xpath("//input[contains(@type, 'pass')]")).sendKeys(password);
		
		//clicking the checkbox
		
		driver.findElement(By.xpath("//input[@id='chkboxOne']")).click();
		
		driver.findElement(By.xpath("//input[@id='chkboxTwo']")).click();
		
		//Thread.sleep(5000);
		
		//login button click
		driver.findElement(By.className("submit")).click();//using click() to click on the button
		
		
	}
	//Getting password from forgot password page
	public static String getPassword(WebDriver driver) throws InterruptedException
	{
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		
		//clicking on the forgot password link using linktext locator. It is used where anchor 'a' tag is there
		driver.findElement(By.linkText("Forgot your password?")).click();
		
		Thread.sleep(2000);
		
		//clicking on the reset button
		
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		
		//Grabbing the text of temporary password
		
		String text1 = driver.findElement(By.cssSelector(".infoMsg")).getText();
		
		String [] text2 = text1.split("'");
		
		//Confusing
		String pwd = text2[1];
		return pwd;
	}

}
