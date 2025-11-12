package Leaf.test;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Leafpage.Framepage;
import Sample.Testcomponent.Basetest;

public class FrameInsideNested extends Basetest {
	@Test
	public void FrameinsidenestedTest() throws IOException {
	
		driver.get("https://www.leafground.com/frame.xhtml");
		Framepage fg = new Framepage(driver);

String Text1= fg.Clicknestedframebutton();

System.out.println(Text1);

down();
	}

	

}
