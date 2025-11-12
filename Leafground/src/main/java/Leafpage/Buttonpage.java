package Leafpage;

import java.awt.Color;
import java.awt.Desktop.Action;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Buttonpage {
	WebDriver driver;
	public Buttonpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[@id=\"j_idt88:j_idt90\"]")
	WebElement Clickbutton;
	@FindBy(xpath="//div[@class=\"route-bar-breadcrumb\"]")
	WebElement Title;
	
	@FindBy(xpath="//button[@id=\"j_idt88:j_idt92\"]")
	WebElement Disablebutton;
	
	@FindBy(xpath = "//button[@id=\"j_idt88:j_idt94\"]")
	WebElement submitButton;
	
	@FindBy(xpath = "//button[@id=\"j_idt88:j_idt96\"]")
	WebElement ColourButton;
	
	@FindBy(xpath = "//button[@id=\"j_idt88:j_idt98\"]")
	WebElement Buttonsize;
	
	@FindBy(xpath = "//button[@id=\"j_idt88:j_idt100\"]")
	WebElement Mouseoverbutton;
	
	
	public String clickbutton() {
		Clickbutton.click();
		return Title.getText();
	}
	public boolean Buttonisdisable() {
		return Disablebutton.isEnabled();
	}
	
	public void Buttonposition() {

Point pos= submitButton.getLocation();
		System.out.println("Submit button postin -X: " + pos.getX() + ",Y: "+ pos.getY());
	}
	
	public void Buttonclour() {
		String	st1 = ColourButton.getCssValue("background-color");
		//Color.getColor(st1).
		System.out.println("Direct button color: " + st1);
	}
	
	public void Buttonsize() {
		int height = Buttonsize.getSize().height;
	int	width = Buttonsize.getSize().width;
	
	System.out.println("Height of button "+ height + " Width of button " + width);
	}
	public void findtheclour(WebDriver driver) {
		Actions act = new Actions(driver);
		act.moveToElement(Mouseoverbutton);
		String st2= Mouseoverbutton.getCssValue("background-color");
		System.out.println("The clour of button when houver a button "+ st2);
	}

}
