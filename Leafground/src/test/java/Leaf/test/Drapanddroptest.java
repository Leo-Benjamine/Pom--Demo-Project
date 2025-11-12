package Leaf.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Leafpage.Draganddroppage;
import Sample.Testcomponent.Basetest;

public class Drapanddroptest extends Basetest {
	@Test
	public void draganddropfunction(){
		
		driver.get("https://www.leafground.com/drag.xhtml");
		Draganddroppage dragdrop = new Draganddroppage(driver);
		dragdrop.Draganddrop();
		down();
		}
	

}
