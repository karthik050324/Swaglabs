package common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browserfactory 
{

	public static WebDriver startBrowser()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\s-karthikeyan2\\eclipse-workspace\\SwagLabs\\Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com");
		return driver;
		
	}

}
