package Leaf.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Leafpage.Framepage;
import Sample.Testcomponent.Basetest;

public class Framecount extends Basetest {
	@Test
	public void CountAFrane() {
		
		driver.get("https://www.leafground.com/frame.xhtml");
		Framepage fg = new Framepage(driver);
		fg.count();
		down();
	}

}
