package cartTestCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.ShoppingCartEvents;

public class VerifyProductAddedFromHomePageInCart extends BaseTest {
	
	HomePageEvents homepage = new HomePageEvents();
	ShoppingCartEvents shoppingcart = new ShoppingCartEvents();
	
	public static final String skuDataVariantID = "43837520085246";
	public static String skuMRP;
	public static String skuSP;
	public static String CartskuSP;
	public static String CartskuMRP;
	public static int totalSkuMRP;
	public static int totalSkuSP;
	public static int totalDiscount;
	
	@Test
	public void verifyProductDetailsInCart() throws InterruptedException
	{
	String message = "<b style='color:green;'>Given:</b> The user navigates to the Novology home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Add any sku from home page <br>"
	               + "<b style='color:green;'>And:</b>   Verify success message should display \"Item has been successfully updated in the cart\" <br>"
	               + "<b style='color:green;'>Then:</b>  Click on Cart icon<br>"
	               + "<b style='color:green;'>And:</b>   Verify image of the sku should be present<br>"
	               + "<b style='color:green;'>And:</b>   Verify sku name should be present<br>"
	               + "<b style='color:green;'>Then:</b>  Verify sku selling price should be present<br>"
	               + "<b style='color:green;'>And:</b>   Verify sku MRP should be present<br>"
	               + "<b style='color:green;'>And:</b>   Verify quantity update field should be present<br>"
	               + "<b style='color:green;'>And:</b>   Verify delete icon should be present<br>";
	logger.info(message);
	homepage.verifyNexxuslogo()
	.closeCookiePopUp()
	.verifyHomePage()
	.verifyCartPosition();
	skuMRP = homepage.getMRPOfSku(skuDataVariantID);
	skuSP = homepage.getSPOfSku(skuDataVariantID);
	homepage.clickOnATCforBestSeller(skuDataVariantID)
	.verifySuccessfullyAddedSkuMessage()
	.clickCartIcon();
	CartskuSP = shoppingcart.getCartSkuSP(skuDataVariantID);
	CartskuMRP = shoppingcart.getCartSkuMRP(skuDataVariantID);
	shoppingcart.isSameText(skuMRP, CartskuMRP.replace(" ", ""));
	shoppingcart.isSameText(skuSP, CartskuSP.replace(" ", ""));
	shoppingcart.verifyCartSliderIsOpen()
	.verifyCartItemDetails(skuDataVariantID);
	}
	
}
