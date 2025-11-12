package Leafpage;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Windowpage {
	WebDriver driver;
	public Windowpage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	
	}
	@FindBy(xpath ="//button[@id=\"openwindow\"]")
	WebElement button;
	//button[@id="j_idt88:j_idt91"]

	@FindBy(xpath ="//button[@id=\"j_idt88:j_idt91\"]")
	WebElement button2;
	//button[@id="j_idt88:j_idt93"]
	@FindBy(xpath ="//button[@id=\"j_idt88:j_idt93\"]")
	WebElement button3;
	public void windowhandle() {
		String parentwindow=driver.getWindowHandle();
		button.click();
		Set<String> Windows= driver.getWindowHandles();
		for(String newwindows : Windows) {
			driver.switchTo().window(newwindows);
		}
		driver.close();
		driver.switchTo().window(parentwindow);
		driver.close();
	}
	public void Multiwindow() {
		String parentwindow= driver.getWindowHandle();
		button2.click();
		Set<String> window=driver.getWindowHandles();
		for(String newwindows : window) {
			driver.switchTo().window(newwindows);
		}
		int count= driver.getWindowHandles().size();
		System.out.println("No of windows" + count);
	}
	public void Closewindow() {
		String praentwinsow=driver.getWindowHandle();
		button3.click();
		Set<String> chilwindow=driver.getWindowHandles();
		for(String windows:chilwindow) {
			if(!windows.equals(chilwindow)) {
				driver.switchTo().window(windows);
				driver.close();
			}
		}
	}
}


