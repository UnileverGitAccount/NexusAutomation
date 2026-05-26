package cartTestCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.ShoppingCartEvents;

public class VerifyCheckoutButtonOnCart extends BaseTest{

	
	HomePageEvents homepage = new HomePageEvents();
	ShoppingCartEvents shoppingcart = new ShoppingCartEvents();
	
	public static final String skuDataVariantID = "48410899349746";
	public static String skuMRP;
	public static String skuSP;
	public static String productTitle;
	
	
	@Test
	public void verifyProductDetailsInCart() throws InterruptedException
	{
	String message = "<b style='color:green;'>Given:</b> The user navigates to the Novology home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Add any sku from home page <br>"
	                + "<b style='color:green;'>And:</b>  Verify checkout button should be present<br>"
	               + "<b style='color:green;'>And:</b>   Click on checkout button<br>"
	               + "<b style='color:green;'>Then:</b>  Verify that checkout CTA should redirect to checkout page<br>";
	logger.info(message);
	homepage.verifyNexxuslogo()
	.closeCookiePopUp()
	.verifyHomePage()
	.verifyCartPosition();
	productTitle = homepage.getProductTitleFromBestSellers(skuDataVariantID);
	homepage.clickOnATCforBestSeller(skuDataVariantID);
	shoppingcart.verifyCartSliderIsOpen()
	.verifyAddedSkuInCart(skuDataVariantID, productTitle)
	.clickAndVerifyCheckoutButton();
	}
	
}
