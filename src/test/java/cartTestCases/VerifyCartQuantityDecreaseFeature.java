package cartTestCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.ShoppingCartEvents;

public class VerifyCartQuantityDecreaseFeature extends BaseTest{
	
	HomePageEvents homepage = new HomePageEvents();
	ShoppingCartEvents shoppingcart = new ShoppingCartEvents();
	
	public static final String skuDataVariantID = "43837520085246";
	public static String skuMRP;
	public static String skuSP;
	public static String CartskuSP;
	public static String CartskuMRP;
	public static String increasedCartskuSP;
	public static String increasedCartskuMRP;
	public static int totalSkuMRP;
	public static int totalSkuSP;
	public static int totalDiscount;
	
	@Test
	public void verifyCartQuantityDecreaseFeature() throws InterruptedException
	{
	String message = "<b style='color:green;'>Given:</b> The user navigates to the Novology home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Add any sku from home page <br>"
	               + "<b style='color:green;'>And:</b>   Verify success message should display \"Item has been successfully updated in the cart\" <br>"
	               + "<b style='color:green;'>Then:</b>  Click on Cart icon<br>"
	               + "<b style='color:green;'>And:</b>   Verify that Cart should have respective sku in it<br>"
	               + "<b style='color:green;'>And:</b>   Verify minus sign to decrease the quantity of product should be present<br>"
	               + "<b style='color:green;'>Then:</b>  Click on minus sign to decrease the quantity of product<br>"
	               + "<b style='color:green;'>And:</b>   Verify that quantity value should updated<br>"
	               + "<b style='color:green;'>And:</b>   Verify that quantity decrease should update(reduce) the payment<br>"
	               + "<b style='color:green;'>And:</b>   Reduce the quantity till 0 product<br>"
	               + "<b style='color:green;'>And:</b>   Verify that it should show empty cart<br>";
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
	CartskuSP = shoppingcart.getCartSkuSP(skuDataVariantID).replace(",", "");
	CartskuMRP = shoppingcart.getCartSkuMRP(skuDataVariantID).replace(",", "");
	shoppingcart.isSameText(skuMRP, CartskuMRP.replace(" ", ""));
	shoppingcart.isSameText(skuSP, CartskuSP.replace(" ", ""));
	shoppingcart.verifyCartSliderIsOpen()
	.clickOnQuantityIncrementIcon(skuDataVariantID);
	increasedCartskuSP = shoppingcart.getCartSkuSP(skuDataVariantID).replaceAll("[^0-9]", "");
	increasedCartskuMRP = shoppingcart.getCartSkuMRP(skuDataVariantID).replaceAll("[^0-9]", "");
	shoppingcart.clickOnQuantityDecreaseIcon(skuDataVariantID);
	String skuQuan = shoppingcart.getCartSkuQuantity(skuDataVariantID);
	totalSkuMRP = shoppingcart.calculateMRPPriceForReducingQty(increasedCartskuMRP, CartskuMRP, skuQuan);
	totalSkuSP = shoppingcart.calculateSellingPriceForReducingQty(increasedCartskuSP, CartskuSP, skuQuan);
	shoppingcart.isSameText(skuMRP.replaceAll("[^0-9]", ""), String.valueOf(totalSkuMRP).replaceAll("[^0-9]", ""));
	shoppingcart.isSameText(skuSP.replaceAll("[^0-9]", ""), String.valueOf(totalSkuSP).replaceAll("[^0-9]", ""));
	shoppingcart.clickOnQuantityDecreaseIcon(skuDataVariantID)
	.verifyEmptyOpenCartSlider();
	
	}

}
