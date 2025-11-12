package Leaf.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Leafpage.Windowpage;
import Sample.Testcomponent.Basetest;

public class Windowhandle extends Basetest {
	

	@Test
	public void Windowhandletest() {
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		Windowpage winpage = new Windowpage(driver);
		winpage.windowhandle();
		
		down();	
	}

}
