package Leaf.test;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Leafpage.Alertpage;
import Sample.Testcomponent.Basetest;

public class Alertpromptdialog extends Basetest {
	@Test
public void PromptAlerttest() {
	
	driver.get("https://www.leafground.com/alert.xhtml;jsessionid=node01lepjexjoeom01qxx2rg9pvsvf8496685.node0");
	
	Alertpage apage =new Alertpage(driver);
	apage.PromptAlert();
	String text = apage.Comfirmtext();
System.out.println(text);
down();
	}
}