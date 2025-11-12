package Leafpage;

import java.awt.RenderingHints.Key;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Textboxpage {
	WebDriver driver;
	public Textboxpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//input[@id=\"j_idt88:name\"]")
	WebElement text;
	
	@FindBy(xpath="//input[@id=\"j_idt88:j_idt91\"]")
	WebElement Append;
	
	@FindBy(xpath="//input[@placeholder=\"Disabled\"]")
	WebElement disable;
	
	@FindBy(xpath="//input[@id=\"j_idt88:j_idt95\"]")
	WebElement Clear;
	@FindBy(xpath="//input[@id=\"j_idt88:j_idt97\"]")
	WebElement Retrive;
	
	@FindBy(xpath="//input[@id=\"j_idt88:j_idt99\"]")
	WebElement Sendtextandemail;
	
	@FindBy(xpath="//input[@id=\"j_idt106:thisform:age\"]")
	WebElement Enterbutton;
	
	@FindBy(xpath="//span[@class=\"ui-message-error-detail\"]")
	WebElement errormessage;
	
	public void Typetext(String name) {
		text.sendKeys("name");
	}
	public void Appendtext(String city) {
		Append.sendKeys(city);
	}
	public boolean Isdiabletext() {
	return	disable.isDisplayed();
	}
	public void Cleartext() {
		Clear.clear();
	}
	public String Retext() {
		return Retrive.getAttribute("value");
	}
	public void Enterandtab() {
		Sendtextandemail.sendKeys("Benjamine");
		Sendtextandemail.sendKeys(Keys.TAB);
	}
	public String Enterandconfirmmessage() {
		Enterbutton.sendKeys(Keys.ENTER);
		return errormessage.getText();
	}
	
}
