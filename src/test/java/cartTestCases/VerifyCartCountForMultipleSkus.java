package cartTestCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.ShoppingCartEvents;

public class VerifyCartCountForMultipleSkus extends BaseTest{

	HomePageEvents homepage = new HomePageEvents();
	ShoppingCartEvents shoppingcart = new ShoppingCartEvents();
	
	public static final String sku1DataVariantID = "43837520085246";
	public static final String sku2DataVariantID = "47366476726526";
	public static final String sku3DataVariantID = "47608437178622";
	
	
	
	@Test
	public void verifyProductDetailsInCart() throws InterruptedException
	{
	String message = "<b style='color:green;'>Given:</b> The user navigates to the Novology home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Add 3-4 skus from home page in cart<br>"
	               + "<b style='color:green;'>Then:</b>  Click on Cart icon<br>"
	               + "<b style='color:green;'>Then:</b>  Increase the quantity of skus <br>"
	               + "<b style='color:green;'>And:</b>   close cart slider<br>"
	               + "<b style='color:green;'>And:</b>   verify cart icon count should be same as cart sku quantity <br>";
	logger.info(message);
	homepage.verifyNexxuslogo()
	.closeCookiePopUp()
	.verifyHomePage()
	.verifyCartPosition();
	homepage.clickOnATCforBestSeller(sku1DataVariantID)
	.clickAndAddSkuNavigatorTillSkuPresence(sku2DataVariantID)
	.clickAndAddSkuNavigatorTillSkuPresence(sku3DataVariantID)
	.clickCartIcon();
	waitForPageLoad(2000);
	shoppingcart.verifyCartSliderIsOpen()
	.clickOnQuantityIncrementIcon(sku2DataVariantID)
	.clickOnQuantityIncrementIcon(sku3DataVariantID);
	String sku1Quan = shoppingcart.getCartSkuQuantity(sku1DataVariantID);
	String sku2Quan = shoppingcart.getCartSkuQuantity(sku2DataVariantID);
	String sku3Quan = shoppingcart.getCartSkuQuantity(sku3DataVariantID);
	shoppingcart.closeCartDrawer();
	int totalSkuQuantity = Integer.valueOf(sku1Quan) +Integer.valueOf(sku2Quan)+Integer.valueOf(sku3Quan);
	homepage.verifyCartIconCount_HomePage(Integer.valueOf(totalSkuQuantity));
	
	//verification for decreasing sku quantity for multiple products
	homepage.clickCartIcon();
	shoppingcart.clickOnQuantityDecreaseIcon(sku3DataVariantID)
	.clickOnQuantityDecreaseIcon(sku2DataVariantID);
	String sku2DecQuan = shoppingcart.getCartSkuQuantity(sku2DataVariantID);
	String sku3DecQuan = shoppingcart.getCartSkuQuantity(sku3DataVariantID);
	shoppingcart.closeCartDrawer();
	int totalSkuQuantity_Dec = Integer.valueOf(sku1Quan) +Integer.valueOf(sku2DecQuan)+Integer.valueOf(sku3DecQuan);
	homepage.verifyCartIconCount_HomePage(Integer.valueOf(totalSkuQuantity_Dec));
	
	
	
	}
}
