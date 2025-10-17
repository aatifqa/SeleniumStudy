package Basic;
import org.openqa.selenium.WebDriver;//added manually
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;

public class SelfIntro
{

	public static void main(String[] args)
	{
		//System.setProperty(null, null)
		//Invoking the browser
		System.setProperty("webdriver.chromedriver", "D:\\Software\\Chrome_driver\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		//Running test in firefox using gecko driver
		//System.setProperty("webdriver.gecko.driver", "D:\\Software\\geckodriver-v0.36.0-win-aarch64\\.geckodriver.exe");
		//WebDriver driver = new FirefoxDriver();
		
		
		
		driver.get("https://rahulshettyacademy.com/");//.get() is used to put web address in the address bar & open the web sites
		String title = driver.getTitle();//getTitle is used to get title of the page.
		System.out.println(title);//Printing the title of the web page
		String url = driver.getCurrentUrl();//getCurrentUrl() is used to get the current url of the web page
		System.out.println(url);
		//driver.close();// close() will close original tab
		driver.quit();// quit() will close all the associated tabs
	}

}
