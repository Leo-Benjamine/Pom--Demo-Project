package Leaf.test;

import org.testng.annotations.Test;

import Leafpage.Buttonpage;
import Sample.Testcomponent.Basetest;

public class Findthesizeofbutton extends Basetest {
	@Test
	public void sizeofbutton() {
driver.get("https://www.leafground.com/button.xhtml");
		
		Buttonpage bpage = new Buttonpage(driver);
		bpage.Buttonsize();
		down();
	}

}
