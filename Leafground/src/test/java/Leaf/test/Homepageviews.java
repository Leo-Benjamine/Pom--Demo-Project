package Leaf.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Leafpage.Sidepanel;
import Sample.Testcomponent.Basetest;

public class Homepageviews extends Basetest{
	@Test
	public void Accesshomepageview() {
		
		driver.get("https://www.leafground.com/");
		Sidepanel side = new  Sidepanel(driver);
		side.clickHomepage(driver);
		side.clickAuth(driver);
		side.clickHomepage(driver);
		side.clickDashboard(driver);
		
		down();
	}
	
	

}
