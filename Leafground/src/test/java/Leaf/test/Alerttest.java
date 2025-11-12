package Leaf.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Leafpage.Alertpage;
import Leafpage.Browserpage;
import Leafpage.Sidepanel;
import Sample.Testcomponent.Basetest;

public class Alerttest extends Basetest {
	@Test
	public void Alertcase() {
		
		driver.get("https://www.leafground.com/alert.xhtml;jsessionid=node01lepjexjoeom01qxx2rg9pvsvf8496685.node0");
		
		Alertpage apage =new Alertpage(driver);
		apage.handlesimpledialog();
		String getresult= apage.result();
		System.out.println(getresult);
		
		down();
		
	}

}
