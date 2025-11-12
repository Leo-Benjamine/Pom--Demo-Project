package Leaf.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Leafpage.Alertpage;
import Sample.Testcomponent.Basetest;

public class SweetmodeldialogAlert extends Basetest {
	@Test
	public void Sweetmodelalerttest() {
		
		driver.get("https://www.leafground.com/alert.xhtml;jsessionid=node01lepjexjoeom01qxx2rg9pvsvf8496685.node0");
		
		Alertpage apage =new Alertpage(driver);
apage.Sweetmodelalert();
apage.Clossicon2();
down();
	}

}
