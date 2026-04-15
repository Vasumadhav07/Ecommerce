package Page_Objects_Model;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ReusableCodes.AbstractComponents;

public class LandingPage extends AbstractComponents{
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;	
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//button[contains(text(),'cookies')]")
	WebElement cookieBtn;
	
	@FindBy(xpath="//a[@title='Login']")
	WebElement loginBtn;
	
	
	@FindBy(xpath="//input[@placeholder='Email address']")
	WebElement userEmail;
	
	@FindBy(css="#password")
	WebElement Password;
	
	@FindBy(css=".tptrack__submition")
	WebElement SubmitBtn;
	
	@FindBy(xpath="//div[@class='tp-invalid']")
	WebElement errorMessage;
	
	

	public void goTO() throws InterruptedException {
		driver.get("https://edgeelegance.in/");	
		cookieBtn.click();
		loginBtn.click();
		scrollBy(0, 500);
		
	}
	
	public ProductPage loginActions(String email , String password) {
		
		userEmail.sendKeys(email);
		Password.sendKeys("Vasu@123");
		SubmitBtn.click();
		ProductPage productPage = new ProductPage(driver);
		return productPage;
		
	}
	
	public WebElement getErrorMessage() {
		waitElementToDisplay(errorMessage);
		errorMessage.getText();
		return errorMessage;
		
		
	}
	

	 	
	
	 
	 

	
		
		

	

}
