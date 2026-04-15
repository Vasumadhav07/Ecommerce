package Page_Objects_Model;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import ReusableCodes.AbstractComponents;

public class orderPage extends AbstractComponents{
WebDriver driver;
	
	public orderPage(WebDriver driver) {
		super(driver);
		this.driver=driver;	
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[@title='Login']")
	WebElement loginBtn;
	
	@FindBy(xpath="//a[text()='Orders']")
	WebElement orderBtn;
	
	@FindBy(css="td a")
	List <WebElement>orderList;
	
	//driver.findElement(By.cssSelector(".customer-page-title")).getText();
	@FindBy(css=".customer-page-title")
	WebElement confirmMessage;
	
	//List<WebElement> links = driver.findElements(By.cssSelector("td a"));
	@FindBy(css="td a")
	List<WebElement>orderHistory;
	
	@FindBy(xpath="//a[contains(text(),'Pink Sequinned Ready to Wear Lehenga Blouse With D')]")
	WebElement productName;
	
	
	public void orderBtnClick() throws InterruptedException {
		loginBtn.click();
		scrollBy(0,300);
		orderBtn.click();		
		
	}
	
	public WebElement selectOrderList() {
	
		   WebElement firstLink = orderHistory.get(0);
	       firstLink.click();
	       return firstLink;
		
	}
	
	public String invoiceProductVerify() throws InterruptedException {
		scrollBy(0,400);
		return productName.getText();
		
		
	}
}
	 

