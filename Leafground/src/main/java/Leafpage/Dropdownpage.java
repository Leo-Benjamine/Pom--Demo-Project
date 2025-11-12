package Leafpage;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Dropdownpage {
WebDriver driver;

public Dropdownpage(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
}
	@FindBy(xpath = "//select[@class=\"ui-selectonemenu\"]")
	WebElement dropdown;
	
	public void dropboxfield() {
		Select select = new Select(dropdown);
		select.selectByVisibleText("Selenium");
		System.out.println("Select the All option");
		

List<WebElement> alloption	= select.getOptions();
		for (WebElement option : alloption) {
			System.out.println(option.getText());
		}
		
		
	}
	


}
