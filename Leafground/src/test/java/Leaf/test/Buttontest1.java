package Leaf.test;

import org.testng.annotations.Test;

import Leafpage.Buttonpage;
import Sample.Testcomponent.Basetest;

public class Buttontest1 extends Basetest{
	@Test
	public void confrimableclickbutton() {
		driver.get("https://www.leafground.com/button.xhtml");
		
		Buttonpage bpage = new Buttonpage(driver);
		String title=	bpage.clickbutton();
		System.out.println(title);
		down();
	}
	
	

}
