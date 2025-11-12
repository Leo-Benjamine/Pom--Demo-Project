package Leaf.test;

import org.testng.annotations.Test;

import Leafpage.Textboxpage;
import Sample.Testcomponent.Basetest;

public class Textfieldtest2 extends Basetest{
	@Test
	public void Texttest() {
	driver.get("https://www.leafground.com/input.xhtml;jsessionid=node0hnywy8f4m6nog66wyzr6oa6z8574074.node0");
	Textboxpage tboxpage = new Textboxpage(driver);
	String  Test= tboxpage.Enterandconfirmmessage();
	System.out.println(Test);
	
	down();
	

}
}