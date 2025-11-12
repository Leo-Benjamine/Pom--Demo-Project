package Leaf.test;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import Leafpage.Buttonpage;
import Sample.Testcomponent.Basetest;

public class ConfirmbuttonDisableornot extends Basetest {
	@Test
	public void Buttonisdisabletestcase() {
	driver.get("https://www.leafground.com/button.xhtml");
	
	Buttonpage bpage = new Buttonpage(driver);
	
	boolean confirm =bpage.Buttonisdisable();
	System.out.println(confirm);
	
	assertEquals(bpage.Buttonisdisable(), "Button is not disabled");
	
	down();

}
}