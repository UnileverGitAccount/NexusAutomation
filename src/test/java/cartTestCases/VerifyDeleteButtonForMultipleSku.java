package cartTestCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.ShoppingCartEvents;

public class VerifyDeleteButtonForMultipleSku extends BaseTest{
	
	HomePageEvents homepage = new HomePageEvents();
	ShoppingCartEvents shoppingcart = new ShoppingCartEvents();
	
	public static final String sku1DataVariantID = "47409394319602";
	public static final String sku2DataVariantID = "47409394221298";
	public static String sku2MRP;
	public static String sku2SP;
	public static String CartskuSP;
	public static String CartskuMRP;
	
	
	@Test
	public void removeSkuFromMultipleSkusInCart() throws InterruptedException
	
	{
		String message = "<b style='color:green;'>Given:</b> The user navigates to the Nexxus home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Add any product in cart <br>"
	               + "<b style='color:green;'>And:</b>   Add another product in cart <br>"
	               + "<b style='color:green;'>And:</b>   Verify that Cart should have both the sku's in it<br>"
	               + "<b style='color:green;'>And:</b>   delete icon should be present along with sku<br>"
	               + "<b style='color:green;'>And:</b>   After deleting any sku, respective sku should not present<br>";
	logger.info(message);
	homepage.verifyNexxuslogo()
	.closeCookiePopUp()
	.verifyHomePage();
	sku2MRP = homepage.getMRPOfSku(sku2DataVariantID);
	sku2SP = homepage.getSPOfSku(sku2DataVariantID);
	homepage.clickOnATCforBestSeller(sku1DataVariantID)
	.clickOnATCforBestSeller(sku2DataVariantID);
	String skuName = shoppingcart.getSkuNameFromCart(sku1DataVariantID);
	shoppingcart.verifyCartSliderIsOpen()
	.getAndVerifyCartCount(2)
	.clickDeleteIconSkuFunctionality(sku1DataVariantID);
	CartskuSP = shoppingcart.getCartSkuSP(sku2DataVariantID);
	CartskuMRP = shoppingcart.getCartSkuMRP(sku2DataVariantID);
	shoppingcart.verifyDeletedSkuShouldNotPresent(skuName,sku1DataVariantID);
	shoppingcart.isSameText(sku2MRP, CartskuMRP.replace(" ", ""));
	shoppingcart.isSameText(sku2SP, CartskuSP.replace(" ", ""));
	shoppingcart.getAndVerifyCartCount(1);
		
	}
	

}
