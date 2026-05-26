package cartTestCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.ShoppingCartEvents;

public class VerifyPriceDetailSection extends BaseTest{
	
	HomePageEvents homepage = new HomePageEvents();
	ShoppingCartEvents shoppingcart = new ShoppingCartEvents();
	
	public static final String skuDataVariantID = "43837520085246";
	public static final String skuDataVariantID2 = "43837520347390";
	public static String skuMRP;
	public static String skuSP;
	public static String skuMRP2;
	public static String skuSP2;
	public static String CartskuSP;
	public static String CartskuMRP;
	public static String CartskuSP2;
	public static String CartskuMRP2;
	public static int totalSkuMRP;
	public static int totalSkuSP;
	public static int totalDiscount;
	
	@Test
	public void verifyPriceDetailSectionInCart() throws InterruptedException
	{
	String message = "<b style='color:green;'>Given:</b> The user navigates to the Novology home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Add any sku from home page <br>"
	               + "<b style='color:green;'>And:</b>   Verify success message should display \"Item has been successfully updated in the cart\" <br>"
	               + "<b style='color:green;'>Then:</b>  Click on Cart icon<br>"
	               + "<b style='color:green;'>And:</b>   Verify Price detail heading should be present<br>"
	               + "<b style='color:green;'>And:</b>   Verify Sub total price should be calculated correctly<br>"
	               + "<b style='color:green;'>Then:</b>  Verify Delivery charges should be present according to sub total or min price <br>"
	               + "<b style='color:green;'>And:</b>   Verify Net payable should be calculated correctly<br>";;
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
	shoppingcart.isSameText(skuMRP.replaceAll("[^0-9]", ""), CartskuMRP.replace(" ", "").replaceAll("[^0-9]", ""));
	shoppingcart.isSameText(skuSP.replaceAll("[^0-9]", ""), CartskuSP.replace(" ", "").replaceAll("[^0-9]", ""));
	shoppingcart.verifyCartSliderIsOpen()
	.verifyPriceDetailSection(CartskuMRP,CartskuSP);
	}

	
	@Test
	public void verifyPriceDetailSectionInCartForMultipleSkus() throws InterruptedException
	{
	String message = "<b style='color:green;'>Given:</b> The user navigates to the Novology home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Add 2-3 sku from home page <br>"
	               + "<b style='color:green;'>Then:</b>  Click on Cart icon<br>"
	               + "<b style='color:green;'>And:</b>   Verify Price detail heading should be present<br>"
	               + "<b style='color:green;'>And:</b>   calculate and verify subtotal<br>"
	               + "<b style='color:green;'>Then:</b>  calculate abd verify discount total<br>"
	               + "<b style='color:green;'>And:</b>   calculate and verify net payable<br>";;
	logger.info(message);
	homepage.verifyNexxuslogo()
	.closeCookiePopUp()
	.verifyHomePage()
	.verifyCartPosition();
	skuMRP = homepage.getMRPOfSku(skuDataVariantID);
	skuSP = homepage.getSPOfSku(skuDataVariantID);
	skuMRP2 = homepage.getMRPOfSku(skuDataVariantID2);
	skuSP2 = homepage.getSPOfSku(skuDataVariantID2);
	homepage.clickOnATCforBestSeller(skuDataVariantID)
	.clickAndAddSkuNavigatorTillSkuPresence(skuDataVariantID2)
	.clickCartIcon();
	CartskuSP = shoppingcart.getCartSkuSP(skuDataVariantID);
	CartskuMRP = shoppingcart.getCartSkuMRP(skuDataVariantID);
	CartskuSP2 = shoppingcart.getCartSkuSP(skuDataVariantID2);
	CartskuMRP2 = shoppingcart.getCartSkuMRP(skuDataVariantID2);
	int totalSP = Integer.valueOf(CartskuSP.replaceAll("[^0-9]", ""))+Integer.valueOf(CartskuSP2.replaceAll("[^0-9]", ""));
	int totalMRP = Integer.valueOf(CartskuMRP.replaceAll("[^0-9]", ""))+Integer.valueOf(CartskuMRP2.replaceAll("[^0-9]", ""));
	int total_Discount = totalMRP-totalSP;
	int netPayable = totalMRP-total_Discount;
	shoppingcart.isSameText(skuMRP.replaceAll("[^0-9]", ""), CartskuMRP.replaceAll("[^0-9]", ""));
	shoppingcart.isSameText(skuSP.replaceAll("[^0-9]", ""), CartskuSP.replaceAll("[^0-9]", ""));
	shoppingcart.verifyPriceDetailForMultipleSku(totalMRP, total_Discount, netPayable);
	}

	
}
