package Elegance.Test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Elegance.TestComponents.BaseTest;   
import Page_Objects_Model.ProductPage;

public class ErrorValidations_Test  extends BaseTest{
    
        @Test (groups={"ErrorMesage"})
        public void LoginValidations() throws IOException, InterruptedException {
        
         String productName = "Pink Sequinned Ready to Wear Lehenga Blouse With Dupatta Potli Bag";
       
         ProductPage productPage =landingPage.loginActions("amansignh99@gmail.com","Vasu@14523");	
         
         Assert.assertEquals("These credentials do not match our records.",landingPage.getErrorMessage() );
       

    }
        @Test
        public void verifyProductName() throws IOException, InterruptedException {
        
         String productName = "Pink Sequinned Ready to Wear Lehenga Blouse With Dupatta Potli Bag";
        // LandingPage landingPage= launchURL();      
         ProductPage productPage =landingPage.loginActions("demoecom123456@gmail.com","Vasu@123");
         productPage.productsList();
         productPage.selectProductByName(productName);
         String actualProduct =productPage.verifyProduct();
         Assert.assertEquals(actualProduct.trim()	,productName );  

    }
    
} 

