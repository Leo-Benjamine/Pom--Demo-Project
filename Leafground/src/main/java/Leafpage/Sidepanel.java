package Leafpage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Sidepanel {
	WebDriver driver;
	public Sidepanel(WebDriver driver) {
		this.driver =driver;
		PageFactory.initElements(driver, this);	
	}
	
	@FindBy(xpath ="//i[@class=\"pi pi-home layout-menuitem-icon\"]")
	WebElement Homepage;
	
	@FindBy(xpath = "//span[normalize-space()='Dashboard']")
	WebElement Dashboard;
	
	@FindBy(css = "//span[normalize-space()='Auth']")
	WebElement Auth;
	
	public void clickHomepage(WebDriver driver) {
		try {
			WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(Homepage));
			Homepage.click();
			System.out.println("Home page clickable");
		}catch (Exception e) {
			System.out.println("Home page not clickable" +e.getMessage());
		}
	}
	
	public void clickDashboard(WebDriver driver) {
		try {
			WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(Dashboard));
			Dashboard.click();
			System.out.println("Dasboard able to clickable");
		}catch (Exception e) {
			System.out.println("Dasboard unable to clickable"+ e.getMessage());
		}
	}

	public void clickAuth(WebDriver driver) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(Auth));
			Auth.click();
			System.out.println("Auth able to clickable");
		}catch (Exception e) {
			System.out.println("Auth able to clickable");
		}
	}

}
