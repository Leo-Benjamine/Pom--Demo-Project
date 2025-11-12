package Leaf.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Leafpage.Windowpage;
import Sample.Testcomponent.Basetest;

public class Closethechildwindow extends Basetest {
	@Test
	public void Closechildwindows() {
		
		driver.get("https://www.leafground.com/window.xhtml");
		Windowpage winpage= new Windowpage(driver);
		winpage.Closewindow();
		
		down();
	}
	

}
