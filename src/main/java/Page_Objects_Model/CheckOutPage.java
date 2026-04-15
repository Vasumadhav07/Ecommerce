package Page_Objects_Model;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ReusableCodes.AbstractComponents;

public class CheckOutPage extends AbstractComponents{
WebDriver driver;

	
	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;	
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[@class='tpcheck-btn']")
	WebElement cartCheckOutBtn;

	@FindBy(css="#checkout-btn")
	WebElement checkOutBtn;
	
	
	//  driver.findElement(By.cssSelector("#checkout-btn")).click(); 
	
	public orderPage checkOutProduct() throws InterruptedException {
		waitElementToClickable(cartCheckOutBtn);
		cartCheckOutBtn.click();
		scrollBy(0,2000);
		checkOutBtn.click();
		orderPage OrderPage = new orderPage(driver);
		return OrderPage;
		
	}

	
	

}
