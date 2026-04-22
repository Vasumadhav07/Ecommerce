package Elegance.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Elegance.TestComponents.BaseTest;
import Elegance.TestComponents.Retry;
import Page_Objects_Model.CheckOutPage;  
import Page_Objects_Model.ProductPage;
import Page_Objects_Model.orderPage;



public class EndToEnd_Test  extends BaseTest{
    
        @Test (dataProvider="getdata",groups= {"Purchase"},retryAnalyzer =Retry.class  )
        public void submitOrder(HashMap<String , String>input) throws IOException, InterruptedException {
        
        // String productName = "Pink Sequinned Ready to Wear Lehenga Blouse With Dupatta Potli Bag";
        // LandingPage landingPage= launchURL();      
         ProductPage productPage =landingPage.loginActions(input.get("email") , input.get(input));
         productPage.productsList();
         productPage.selectProductByName(input.get("productName"));
         CheckOutPage checkOutPage = productPage.addToCartBtn();
      
         orderPage OrderPage = checkOutPage.checkOutProduct();
         Thread.sleep(300);
         driver.navigate().refresh();
         
         OrderPage.orderBtnClick();
         OrderPage.selectOrderList();
         String message = driver.findElement(By.cssSelector(".customer-page-title")).getText();
         Assert.assertEquals(message, "Order information");
        // driver.close();
       

    }   
           
        @Test (dependsOnMethods= {"submitOrder"} ,  retryAnalyzer =Retry.class)
       
             public void CheckProductAvailable() throws InterruptedException {
        	 String productName = "Printed Ready to Wear Lehenga & Blouse With Dupatta";
             // LandingPage landingPage= launchURL();      
              ProductPage productPage =landingPage.loginActions("amansignh99@gmail.com","Vasu@123");
              productPage.productsList();
              productPage.selectProductByName(productName);
             // productPage.outOfStock();
              String errorMessage = driver.findElement(By.xpath("//span[@class='tpproduct-details__tag']")).getText();
              Assert.assertEquals(errorMessage, "Out of stock");

        }
        
     
        @DataProvider
        
        public Object[][] getdata() throws IOException {
        	
        	//HashMap<String , String> map = new HashMap<String , String>()
        	
        	List <HashMap<String , String>> data = jsonData(System.getProperty("user.dir")+"\\src\\test\\java\\Elegance\\testdatasets\\loginData.json");
        	return new Object[][] {{data.get(0)} ,{data.get(1)}};
        	
        }         
        
        
        
        
        
     
        
        
}

        


