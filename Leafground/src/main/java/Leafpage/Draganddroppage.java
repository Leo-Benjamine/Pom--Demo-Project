package Leafpage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Draganddroppage {
	WebDriver driver;
	public Draganddroppage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@id=\"form:drag_content\"]")
	WebElement Sources;
	
	@FindBy(xpath="//div[@id=\"form:drop_content\"]")
	WebElement Target;
	
	
	
	public void Draganddrop() {
		try {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(Sources));
			wait.until(ExpectedConditions.visibilityOf(Target));
			Actions action = new Actions(driver);
			action.dragAndDrop(Sources, Target).perform();
			System.out.println("Drag and drop successful");
		}catch (Exception e) {
			System.out.println("Drag and drop Unable successful");
		}
	}

}
