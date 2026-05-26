package cartTestCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.ShoppingCartEvents;

public class VerifyCartQuantityIncreaseFeature extends BaseTest{

	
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
	public void verifyCartQuantityIncreaseFeature() throws InterruptedException
	{
	String message = "<b style='color:green;'>Given:</b> The user navigates to the Novology home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Add any sku from home page <br>"
	               + "<b style='color:green;'>And:</b>   Verify success message should display \"Item has been successfully updated in the cart\" <br>"
	               + "<b style='color:green;'>Then:</b>  Click on Cart icon<br>"
	               + "<b style='color:green;'>And:</b>   Verify that Cart should have respective sku in it<br>"
	               + "<b style='color:green;'>And:</b>   Verify plus sign to increase the quantity of product should be present<br>"
	               + "<b style='color:green;'>Then:</b>  Click on plus sign to increase the quantity of product<br>"
	               + "<b style='color:green;'>And:</b>   Verify that quantity value should updated<br>"
	               + "<b style='color:green;'>And:</b>   Verify that quantity update should update the payment<br>"
	               + "<b style='color:green;'>And:</b>   Verify that maximum limit of quantity update should be 5<br>"
	               + "<b style='color:green;'>And:</b>   Verify error message if max limit has reached<br>";
	logger.info(message);
	homepage.verifyNexxuslogo()
	.closeCookiePopUp()
	.verifyHomePage()
	.verifyCartPosition();
	skuMRP = homepage.getMRPOfSku(skuDataVariantID).replaceAll("[^0-9]", "");
	skuSP = homepage.getSPOfSku(skuDataVariantID).replaceAll("[^0-9]", "");
	homepage.clickOnATCforBestSeller(skuDataVariantID)
	.verifySuccessfullyAddedSkuMessage()
	.clickCartIcon();
	CartskuSP = shoppingcart.getCartSkuSP(skuDataVariantID);
	CartskuMRP = shoppingcart.getCartSkuMRP(skuDataVariantID);
	shoppingcart.isSameText(skuMRP, CartskuMRP.replace(" ", "").replaceAll("[^0-9]", ""));
	shoppingcart.isSameText(skuSP, CartskuSP.replace(" ", "").replaceAll("[^0-9]", ""));
	shoppingcart.verifyCartSliderIsOpen()
	.clickOnQuantityIncrementIcon(skuDataVariantID);
	String skuQuan = shoppingcart.getCartSkuQuantity(skuDataVariantID);
	totalSkuMRP = shoppingcart.calculateMRPPrice(skuMRP, skuQuan);
	totalSkuSP = shoppingcart.calculateSellingPrice(skuSP, skuQuan);
	totalDiscount = shoppingcart.calculateDiscountPrice(skuMRP, skuSP, skuQuan);
    CartskuSP = shoppingcart.getCartSkuSP(skuDataVariantID);
	CartskuMRP = shoppingcart.getCartSkuMRP(skuDataVariantID);
	shoppingcart.isSameText(String.valueOf(totalSkuMRP).replaceAll("[^0-9]", ""), String.valueOf(CartskuMRP).replaceAll("[^0-9]", ""));
	shoppingcart.isSameText(String.valueOf(totalSkuSP).replaceAll("[^0-9]", ""), String.valueOf(CartskuSP).replaceAll("[^0-9]", ""));
	shoppingcart.closeCartDrawer();
	homepage.clickAndAddSkuNavigatorTillSkuPresence("47366476726526").clickCartIcon();
	for (int i = 0; i < 5; i++) {
		System.out.println("Print : " +i);
		shoppingcart.clickOnQuantityIncrementIcon("47366476726526");
	}
	shoppingcart.verifyCartMaxQuantityMessageisPresent();
	}
}
