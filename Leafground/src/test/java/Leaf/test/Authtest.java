package Leaf.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Leafpage.Authpage;
import Leafpage.Sidepanel;
import Sample.Testcomponent.Basetest;

public class Authtest extends Basetest {
	@Test
	public void Auth() {
		
		
		driver.get("https://www.leafground.com/");
		Sidepanel side = new  Sidepanel(driver);
		side.clickHomepage(driver);
		side.clickAuth(driver);
		Authpage apage = new Authpage(driver);
		apage.clickBasicAuth(driver);
		
		down();
	}

}
