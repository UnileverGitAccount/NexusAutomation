package cartTestCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.ShoppingCartEvents;

public class VerifyDeleteButtonForSingleSku extends BaseTest {

	HomePageEvents homepage = new HomePageEvents();
	ShoppingCartEvents shoppingcart = new ShoppingCartEvents();
	
	public static final String skuDataVariantID = "47409394319602";
	
	@Test
	public void deleteSingleSkuFromCart() throws InterruptedException
	
	{
		String message = "<b style='color:green;'>Given:</b> The user navigates to the Nexxus home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Add any product in cart <br>"
	               + "<b style='color:green;'>And:</b>   Verify that Cart should have respective sku in it<br>"
	               + "<b style='color:green;'>And:</b>   verify delete icon should be present<br>"
	               + "<b style='color:green;'>Then:</b>  click on delete icon<br>"
	               + "<b style='color:green;'>And:</b>   Verify that cart should be empty now<br>";
	logger.info(message);
	homepage.verifyNexxuslogo()
	.closeCookiePopUp()
	.verifyHomePage();
	homepage.clickOnATCforBestSeller(skuDataVariantID);
	shoppingcart.verifyCartSliderIsOpen()
	.verifyDeleteIconPresence(skuDataVariantID)
	.clickDeleteIconSkuFunctionality(skuDataVariantID)
	.verifyEmptyOpenCartSlider();
	}
}
