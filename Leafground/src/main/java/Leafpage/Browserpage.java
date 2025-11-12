package Leafpage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Browserpage {
	WebDriver driver;
	public Browserpage(WebDriver driver) {
		this.driver =driver;
		PageFactory.initElements(driver, this);	
	}
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[2]/div[1]/form[2]/ul[1]/li[2]/a[1]")
	WebElement Browser;
	//li[@id="menuform:m_overlay"]
	@FindBy(xpath ="//li[@id=\"menuform:m_overlay\"]")
	WebElement Alert;

	@FindBy(xpath="//li[@id=\"menuform:m_frame\"]")
	WebElement Frame;
	
	@FindBy(xpath="//li[@id=\"menuform:m_window\"]")
	WebElement Window;
	
	@FindBy(xpath="//li[@id=\"menuform:m_drag\"]")
	WebElement Drag;
	
	public void Clickablebrowser() {
		try {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(Browser));
			Browser.click();
			System.out.println("Able to clickable Brower");
		}catch(Exception e) {
			System.out.println("Unable to clickable Brower");		
		}
	}	
	public void ClickableAlert() {
		try {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(Alert));
			Alert.click();
			System.out.println("Able to clickable Brower");
		}catch(Exception e) {
			System.out.println("Unable to clickable Brower");
			
		}
	}
	public void ClickableFrame() {
		try {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(Frame));
			Frame.click();
			System.out.println("Able to clickable Brower");
		}catch(Exception e) {
			System.out.println("Unable to clickable Brower");
			
		}
	}
	public void ClickableWindow() {
		try {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(Window));
			Window.click();
			System.out.println("Able to clickable Brower");
		}catch(Exception e) {
			System.out.println("Unable to clickable Brower");
			
		}
	}
	public void ClickableDrag() {
		try {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(Drag));
			Drag.click();
			System.out.println("Able to clickable Brower");
		}catch(Exception e) {
			System.out.println("Unable to clickable Brower");
			
		}
	}
}
