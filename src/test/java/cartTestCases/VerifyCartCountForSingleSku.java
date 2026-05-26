package cartTestCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.ShoppingCartEvents;

public class VerifyCartCountForSingleSku extends BaseTest{

	
	HomePageEvents homepage = new HomePageEvents();
	ShoppingCartEvents shoppingcart = new ShoppingCartEvents();
	
	public static final String skuDataVariantID = "43837520085246";
	public static String skuMRP;
	public static String skuSP;
	public static String productTitle;
	
	
	@Test
	public void verifyProductDetailsInCart() throws InterruptedException
	{
	String message = "<b style='color:green;'>Given:</b> The user navigates to the Novology home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Add any sku from home page <br>"
	               + "<b style='color:green;'>And:</b>   Verify success message should display \"Item has been successfully updated in the cart\" <br>"
	               + "<b style='color:green;'>Then:</b>  Click on Cart icon<br>"
	               + "<b style='color:green;'>Then:</b>  Increase the quantity of sku <br>"
	               + "<b style='color:green;'>And:</b>   close cart slider<br>"
	               + "<b style='color:green;'>And:</b>   verify cart icon count should be same as cart sku quantity <br>"
	               + "<b style='color:green;'>Then:</b>  Open the cart again<br>"
	               + "<b style='color:green;'>Then:</b>  Decrease the quantity of sku<br>"
	               + "<b style='color:green;'>Then:</b>  close cart slider<br>"
	               + "<b style='color:green;'>And:</b>   verify cart icon count should be same as cart sku quantity <br>";
	logger.info(message);
	homepage.verifyNexxuslogo()
	.closeCookiePopUp()
	.verifyHomePage()
	.verifyCartPosition();
	productTitle = homepage.getProductTitleFromBestSellers(skuDataVariantID);
	skuMRP = homepage.getMRPOfSku(skuDataVariantID);
	skuSP = homepage.getSPOfSku(skuDataVariantID);
	homepage.clickOnATCforBestSeller(skuDataVariantID)
	.verifySuccessfullyAddedSkuMessage()
	.clickCartIcon();
	shoppingcart.verifyCartSliderIsOpen()
	.clickOnQuantityIncrementIcon(skuDataVariantID);
	String skuQuan = shoppingcart.getCartSkuQuantity(skuDataVariantID);
	shoppingcart.closeCartDrawer();
	homepage.verifyCartIconCount_HomePage(Integer.valueOf(skuQuan));
	homepage.clickCartIcon();
	shoppingcart.clickOnQuantityDecreaseIcon(skuDataVariantID);
	String skuDecreasedQuan = shoppingcart.getCartSkuQuantity(skuDataVariantID);
	shoppingcart.closeCartDrawer();
	homepage.verifyCartIconCount_HomePage(Integer.valueOf(skuDecreasedQuan));
	
	
	}
}
