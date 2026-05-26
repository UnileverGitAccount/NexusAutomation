package cartTestCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.ShoppingCartEvents;

public class VerifyOfferNudgePresence extends BaseTest{

	HomePageEvents homepage = new HomePageEvents();
	ShoppingCartEvents shoppingcart = new ShoppingCartEvents();
	
	public static final String skuDataVariantID = "43837520085246";
	public static String CartskuSP;
	
	
	@Test
	public void offerNudgePresenceInCart() throws InterruptedException
	
	{
		String message = "<b style='color:green;'>Given:</b> The user navigates to the Novology home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Add any product in cart <br>"
	               + "<b style='color:green;'>And:</b>   Verify success message should display \"Item has been successfully updated in the cart\" <br>"
	               + "<b style='color:green;'>Then:</b>  Click on Cart icon<br>"
	               + "<b style='color:green;'>And:</b>   Verify that Cart should have respective sku in it<br>"
	               + "<b style='color:green;'>And:</b>   verify offer nudge should be present <br>";
	logger.info(message);
	homepage.verifyNexxuslogo()
	.closeCookiePopUp()
	.verifyHomePage();
	homepage.clickOnATCforBestSeller(skuDataVariantID)
	.verifySuccessfullyAddedSkuMessage()
	.clickCartIcon();
	CartskuSP = shoppingcart.getCartSkuSP(skuDataVariantID);
	shoppingcart.verifyCartSliderIsOpen()
	.verifyOfferNudgePresence(CartskuSP,"799");
		
	}
}
