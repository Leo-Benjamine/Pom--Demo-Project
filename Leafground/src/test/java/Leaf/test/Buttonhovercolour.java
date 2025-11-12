package Leaf.test;

import org.testng.annotations.Test;

import Leafpage.Buttonpage;
import Sample.Testcomponent.Basetest;

public class Buttonhovercolour extends Basetest {
@Test
	public void hoverbuton() {
	driver.get("https://www.leafground.com/button.xhtml");
	
	Buttonpage bpage = new Buttonpage(driver);
	bpage.findtheclour(driver);
	
	down();
	
	}
}
