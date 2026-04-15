package Page_Objects_Model;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ReusableCodes.AbstractComponents;

public class ProductPage extends AbstractComponents {
	WebDriver driver;
	
	public ProductPage(WebDriver driver) {
		super(driver);
		this.driver=driver;	
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//a[contains(text(),'Shop')]")
	WebElement shopBtn;
	
	By product = By.cssSelector("h3 a");
	
	@FindBy(css="h3 a")
	List <WebElement> products;
	
	@FindBy(xpath="//button[@name='add_to_cart']")
	WebElement cartBtn;
	
	@FindBy(xpath="//h3[@class='tpproduct-details__title']")
	WebElement product1;
	
	//out of product element
	@FindBy(xpath="//span[@class='tpproduct-details__tag']")
	WebElement outOfProduct;
	
	
	public List<WebElement> productsList() {
		shopBtn.click();
		waitElementToAppear(product);
		return products;		
	}
	
	public WebElement selectProductByName(String productName ) {
		WebElement prod = productsList().stream().filter(p -> p.getText().trim().equals(productName)) .findFirst().orElse(null);//productsList() is used becaue it willl return the product after wait 
		prod.click();		
		return prod;	
	}
	
	public CheckOutPage addToCartBtn() throws InterruptedException   {
		scrollBy(0,400) ;
		waitElementToClickable(cartBtn);
		cartBtn.click();	
		CheckOutPage checkOutPage = new CheckOutPage(driver);
		 return checkOutPage;
	}
	
//	public String outOfStock() {
//		waitElementToDisplay(outOfProduct);
//		return outOfProduct.getText();
//	}

	public String verifyProduct() {
		waitElementToDisplay(product1);
		return product1 .getText();
		
	}


	
	
	
	
	
	
	

	 	
	
	 
	 

	
		
		

	

}
