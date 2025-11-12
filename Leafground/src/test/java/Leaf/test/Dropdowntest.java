package Leaf.test;

import org.testng.annotations.Test;

import Leafpage.Dropdownpage;
import Sample.Testcomponent.Basetest;

public class Dropdowntest extends Basetest  {
	@Test
	public void dropdowntest() {
		driver.get("https://www.leafground.com/select.xhtml");
		
		Dropdownpage drop = new Dropdownpage(driver);
		drop.dropboxfield();
		down();
	}

}
