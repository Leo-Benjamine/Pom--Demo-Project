package Leafpage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Authpage {
	WebDriver driver;
	public Authpage(WebDriver driver) {
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="//button[@type=\"button\"]")
	WebElement BasicAuth;
	
	
	public void clickBasicAuth(WebDriver driver) {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.elementToBeClickable(BasicAuth));
	        BasicAuth.click();
	        System.out.println("Basic Auth button clicked successfully");
	    } catch (Exception e) {
	        System.out.println("Basic Auth button not clickable: " + e.getMessage());
	    }
	}

}
