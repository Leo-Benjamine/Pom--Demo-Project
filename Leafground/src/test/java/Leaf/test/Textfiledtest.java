package Leaf.test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Leafpage.Textboxpage;
import Sample.Testcomponent.Basetest;

public class Textfiledtest extends Basetest{
	@Test
	public void Texttesclass() throws IOException, InterruptedException {
	
		driver.get("https://www.leafground.com/input.xhtml;jsessionid=node0hnywy8f4m6nog66wyzr6oa6z8574074.node0");
		
		Textboxpage tboxpage = new Textboxpage(driver);
		
		tboxpage.Typetext("Leo benjamine");
		Thread.sleep(2000);
		tboxpage.Appendtext(" India");
		Thread.sleep(2000);

       // Assert.assertEquals(tboxpage.Isdiabletext(), "Disabled the textbox");
        
        tboxpage.Cleartext();
        Thread.sleep(2000);
       String Value =(String) tboxpage.Retext();
        System.out.println("Retrive the text" + Value);
        tboxpage.Enterandtab();
        
        down();
		
	}
	
}
