package cartTestCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.ShoppingCartEvents;

public class VerifyCartWithSingleItem extends BaseTest{

	
	HomePageEvents homepage = new HomePageEvents();
	ShoppingCartEvents shoppingcart = new ShoppingCartEvents();
	
	public static final String skuDataVariantID = "48410899349746";
	public static String productTitle;
	
	
	@Test
	public void verifyCartWhenSingleItemPresent() throws InterruptedException
	{
	String message = "<b style='color:green;'>Given:</b> The user navigates to the Novology home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Verify cart icon is present <br>"
	               + "<b style='color:green;'>Then:</b>  Add any sku from home page <br>"
	               + "<b style='color:green;'>And:</b>   Verify that cart icon should open cart slider<br>"
	               + "<b style='color:green;'>And:</b>   Verify that Cart should have respective sku in it<br>";
	logger.info(message);
	homepage.verifyNexxuslogo()
	.closeCookiePopUp()
	.verifyHomePage()
	.verifyCartPosition();
	productTitle = homepage.getProductTitleFromBestSellers(skuDataVariantID);
	homepage.clickOnATCforBestSeller(skuDataVariantID);
	shoppingcart.verifyCartSliderIsOpen()
	.verifyAddedSkuInCart(skuDataVariantID, productTitle)
	.closeCartDrawer();
	}
	
}
