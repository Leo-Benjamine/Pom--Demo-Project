package Leafpage;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Alertpage {
	WebDriver driver;
	
	public Alertpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[@class=\"ui-button-text ui-c\"]")
	WebElement Simpledialog;
	
	@FindBy(xpath = "//span[@id='simple_result']")
	WebElement sussessmessage;
	
	@FindBy(xpath="//button[@id=\"j_idt88:j_idt93\"]//span[@class=\"ui-button-text ui-c\"]")
	WebElement Confirmdialog;
	
	@FindBy(xpath="//span[@id=\"result\"]")
	WebElement message1;
	@FindBy(xpath="//button[@id=\"j_idt88:j_idt95\"]//span[@class=\"ui-button-text ui-c\"]")
	WebElement Simpledialog1;

	@FindBy(xpath="//span[@class=\"ui-button-icon-left ui-icon ui-c pi pi-check\"][1]")
	WebElement Dissmissbutton;
	@FindBy(xpath="//button[@id=\"j_idt88:j_idt100\"]//span[@class=\"ui-button-text ui-c\"]")
	WebElement Sweetmodeldialog;
	//a[@class="ui-dialog-titlebar-icon ui-dialog-titlebar-close ui-corner-all ui-state-hover"]
	@FindBy(xpath="//a[@class=\"ui-dialog-titlebar-icon ui-dialog-titlebar-close ui-corner-all ui-state-hover\"]")
	WebElement Clossicon;
	
	@FindBy(xpath="//button[@id=\"j_idt88:j_idt100\"]")
	WebElement SweetModalDialog;
	
	@FindBy(xpath="/html[1]/body[1]/div[1]/div[5]/div[2]/form[1]/div[1]/div[1]/div[4]/div[1]/div[1]/a[1]")
	WebElement Closeicon2;
	
	@FindBy(xpath="//button[@id=\"j_idt88:j_idt104\"]//span[@class=\"ui-button-text ui-c\"]")
	WebElement Alertromptdialog;
	
	@FindBy(xpath="//button[@id=\"j_idt88:j_idt106\"]//span[@class=\"ui-button-text ui-c\"]")
	WebElement Sweetalert;
	
	@FindBy(xpath="//button[@id=\"j_idt88:j_idt104\"]")
	WebElement promtdialog;
	//span[@id="confirm_result"]
	@FindBy(xpath="	//span[@id=\"confirm_result\"]")
	WebElement Confrimresult;
	
	
	public void handlesimpledialog() { 
		Simpledialog.click();
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
	}
	public String result() {
		return sussessmessage.getText();
	
	}
	public void handleconfirmdialog() {
		Confirmdialog.click();
		Alert alert= driver.switchTo().alert();
		alert.dismiss();	
	}
	public String reslut2() {
		return message1.getText();
	}
	public void simpleseetalert() {
		Simpledialog1.click();
		Dissmissbutton.click();
	}
	public void Sweetmodelalert() {
		SweetModalDialog.click();
}
	public void Clossicon2() {
		try{WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(Closeicon2));
		Closeicon2.click();
		System.out.println("Able click the element");
		}catch(Exception e){
			System.out.println("Unable to click the element");	
		}
	}
		public void PromptAlert() {
			try{promtdialog.click();
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.alertIsPresent());
		
			Alert alert= driver.switchTo().alert();
			alert.sendKeys("Leo Benjamine");
			alert.accept();
			System.out.println("Able to accpete the alert");
		}catch(Exception e){
			System.out.println("Unable to accpete the alert");
		}
		}	
		public String Comfirmtext() {
			return Confrimresult.getText();
		}
	}


