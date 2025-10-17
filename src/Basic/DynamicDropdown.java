package Basic;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicDropdown {

	public static void main(String[] args) throws InterruptedException {
		//Invoking the browser
				//System.setProperty("webdriver.chromedriver", "D:\\Software\\Chrome_driver\\chromedriver.exe");
				WebDriver driver = new ChromeDriver();
				
				//maximized the window
				driver.manage().window().maximize();
				
				//navigating to url
				driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
				
				
				//Clicking in passengers dropdown
				
				 driver.findElement(By.id("divpaxinfo")).click();
				 
				 Thread.sleep(2000);
				 //Clicking on plus icon of Adult
				 driver.findElement(By.id("hrefIncAdt")).click();
				 
				 //Clicking on  child plus icon 5 times
				 
				int i = 0;
				
				while(i<4)
				{
					driver.findElement(By.id("hrefIncChd")).click();
					i++;
				}
				int j = 0;
				
				Thread.sleep(3000);
				
				
				//clicking on minus icon
				while(j<2)
				{
					driver.findElement(By.id("hrefDecChd")).click();
					j++;
				}
				
				//Clicking plus icon of infant
				
				driver.findElement(By.id("hrefIncInf")).click();
				
				//Clicking on done
				driver.findElement(By.id("btnclosepaxoption")).click();
				
				//getting the selected options text
				
				String psg = driver.findElement(By.id("divpaxinfo")).getText();
				
				System.out.println(psg);
				
				
				//Dynamic Dropdown - source & destination
				//ctl00_mainContent_ddl_originStation1_CTXT
				
				driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
				
				Thread.sleep(2000);
				
				//Destination station
				
				driver.findElement(By.xpath("//a[@value='COK']")).click();
				
				Thread.sleep(3000);
				
				//Source station
				
				driver.findElement(By.xpath("(//a[@value='PAT'])[2]")).click();
				
				//Autosuggestive dropdown
				
				
				//clicking on the dropdown of country
				driver.findElement(By.id("autosuggest")).sendKeys("pol");//Entering text 'pol' in the country dropdown
				
				Thread.sleep(3000);
				
				//searching the country in dropdown
				List<WebElement> option = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
				
				for(WebElement country : option)
				{
					if(country.getText().equalsIgnoreCase("Poland"))
					{
						country.click();
						break;
					}
				}
				
				

	}

}
