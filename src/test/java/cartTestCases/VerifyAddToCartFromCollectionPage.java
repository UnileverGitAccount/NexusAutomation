package cartTestCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.CollectionPageEvents;
import pageEvents.HomePageEvents;
import pageEvents.ShoppingCartEvents;

public class VerifyAddToCartFromCollectionPage extends BaseTest{

	
	HomePageEvents homepage = new HomePageEvents();
	ShoppingCartEvents shoppingcart = new ShoppingCartEvents();
	CollectionPageEvents collectionPage = new CollectionPageEvents();
	
	public static final String skuDataVariantID = "47481456656626";
	public static String skuMRP;
	public static String skuSP;
	public static String CartskuSP;
	public static String CartskuMRP;
	public static String CartFreeBieMRP;
	public static int totalSkuMRP;
	public static int totalSkuSP;
	public static int totalDiscount;
	
	@Test
	public void verifyAddToCartFromCollection() throws InterruptedException
	{
	String message = "<b style='color:green;'>Given:</b> The user navigates to the Nexxus home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Navigate to any of the collection page <br>"
	               + "<b style='color:green;'>And:</b>   Add any product from collection page<br>"
	               + "<b style='color:green;'>And:</b>   Verify Price detail heading should be present<br>"
	               + "<b style='color:green;'>And:</b>   Verify Sub total price should be calculated correctly<br>"
	               + "<b style='color:green;'>Then:</b>  Verify Delivery charges should be present according to sub total or min price <br>"
	               + "<b style='color:green;'>And:</b>   Verify Net payable should be calculated correctly<br>";;
	logger.info(message);
	homepage.verifyNexxuslogo()
	.closeCookiePopUp()
	.verifyHomePage()
	.verifyCartPosition()
	.hoverNavbarHeaderMenu("OUR PRODUCTS ")
	.clickHeaderDropdownOptions("Moisture");
	skuMRP = collectionPage.getMRPOfSkuFromCollection(skuDataVariantID);
	skuSP = collectionPage.getSPOfSkuFromCollection(skuDataVariantID);
	collectionPage.clickATCForParticularSku(skuDataVariantID);
	shoppingcart.verifyCartSliderIsOpen();
	CartskuSP = shoppingcart.getCartSkuSP(skuDataVariantID);
	CartskuMRP = shoppingcart.getCartSkuMRP(skuDataVariantID);
	CartFreeBieMRP = shoppingcart.getFreeBieMrp();
	int totalMRP = Integer.valueOf(skuMRP.replaceAll("[^0-9]", ""))+Integer.valueOf(CartFreeBieMRP.replaceAll("[^0-9]", ""));
	shoppingcart.isSameText(skuMRP, CartskuMRP);
	shoppingcart.isSameText(skuSP.replaceAll("[^0-9]", ""), CartskuSP.replaceAll("[^0-9]", ""));
	shoppingcart.verifyPriceDetailSection(Integer.toString(totalMRP),CartskuSP);
	}
	
	
}
