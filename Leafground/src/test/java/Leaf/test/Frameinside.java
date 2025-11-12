package Leaf.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Leafpage.Framepage;
import Sample.Testcomponent.Basetest;

public class Frameinside extends Basetest {
	@Test
	public void Insideframe() {
	
	driver.get("https://www.leafground.com/frame.xhtml");
	Framepage fg = new Framepage(driver);
	String text =fg.Clickframebutton();
	System.out.println(text);
	
	down();
}}
