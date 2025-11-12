package Sample.Testcomponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Basetest {
	protected WebDriver driver;
	public WebDriver intialzerDriver() throws IOException {
		
		Properties prop = new Properties();
		FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+"/src/main/java/Sampleproject/resources/GlobalData.properties");
		prop.load(fis);
		String browser= prop.getProperty("browser");
		if(browser.equalsIgnoreCase("Chrome")) {
			WebDriverManager.chromedriver().setup();
			 driver = new ChromeDriver();	
		}else if (browser.equalsIgnoreCase("Firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver= new FirefoxDriver();	
		}else if(browser.equalsIgnoreCase("edge")){
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}else{
			throw new RuntimeException("Browser not support");
			}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
		}
		@BeforeMethod
		public WebDriver lanchthebrowser() throws IOException {
			driver = intialzerDriver();
			return driver;
		}
	public void down() {
		driver.close();	
	}
	public String getscreenshort(String testcasename, WebDriver driver) {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user+dir")+"//report//"+ testcasename+" .png");
		return System.getProperty("user+dir")+"//report//"+ testcasename+" .png";
	}

}
