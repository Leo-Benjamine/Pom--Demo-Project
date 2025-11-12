package Leafpage;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Framepage {
	WebDriver driver;
	public Framepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
@FindBy(xpath ="//button[@id=\"Click\"]")
WebElement button1;

@FindBy(xpath ="//button[@id=\"Click\"]")
WebElement button2;

@FindBy(tagName = "iframe")
List<WebElement> count;



public String Clickframebutton() {
 driver.switchTo().frame(0);
 button1.click();
 return button1.getText();
}

public String Clicknestedframebutton() {
	driver.switchTo().frame(1);
	driver.switchTo().frame("2");
	button2.click();
	return button2.getText();
}

public void count() {
	int Count=count.size();
	System.out.println(Count);
	
}

	

}
