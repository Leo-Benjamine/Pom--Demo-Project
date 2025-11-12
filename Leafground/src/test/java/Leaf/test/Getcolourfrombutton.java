package Leaf.test;

import org.testng.annotations.Test;

import Leafpage.Buttonpage;
import Sample.Testcomponent.Basetest;

public class Getcolourfrombutton extends Basetest {
	@Test
	public void Getcolourfrombuttontest() {
		
		driver.get("https://www.leafground.com/button.xhtml");
		
		Buttonpage bpage = new Buttonpage(driver);
		bpage.Buttonclour();
		down();
	}

}
