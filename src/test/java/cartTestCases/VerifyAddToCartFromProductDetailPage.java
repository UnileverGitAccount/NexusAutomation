package cartTestCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.ProductPageEvents;
import pageEvents.ShoppingCartEvents;

public class VerifyAddToCartFromProductDetailPage extends BaseTest{

	
	HomePageEvents homepage = new HomePageEvents();
	ShoppingCartEvents shoppingcart = new ShoppingCartEvents();
	ProductPageEvents productPage = new ProductPageEvents();
	
	public static final String skuDataVariantID = "47409394319602";
	public static final String skuDataVariantID2 = "47714630140146";
	public static String skuMRP;
	public static String skuSP;
	public static String CartskuSP;
	public static String CartskuMRP;
	public static String CartskuSP2;
	public static String CartskuMRP2;
	public static int totalSkuMRP;
	public static int totalSkuSP;
	public static int totalDiscount;
	
	@Test
	public void verifyaddtocartfromProductDetailPage() throws InterruptedException
	{
	String message = "<b style='color:green;'>Given:</b> The user navigates to the Novology home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Select any product for home page <br>"
	               + "<b style='color:green;'>And:</b>   Click on Add to cart from product detail page<br>"
	               + "<b style='color:green;'>Then:</b>  Click on Cart icon<br>"
	               + "<b style='color:green;'>And:</b>   Verify Price detail heading should be present<br>"
	               + "<b style='color:green;'>And:</b>   Verify Sub total price should be calculated correctly<br>"
	               + "<b style='color:green;'>Then:</b>  Verify Delivery charges should be present according to sub total or min price <br>"
	               + "<b style='color:green;'>And:</b>   Verify Net payable should be calculated correctly<br>";;
	logger.info(message);
	homepage.verifyNexxuslogo()
	.closeCookiePopUp()
	.verifyHomePage()
	.verifyCartPosition()
	.clickOnProductImage(skuDataVariantID);
	skuMRP = productPage.getMRPOfSkuFromProductDetail(skuDataVariantID);
	skuSP = productPage.getSPOfSkuFromProductDetail(skuDataVariantID);
	productPage.clickOnAddToCartButton_ProductPage(skuDataVariantID);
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
	shoppingcart.verifyCartSliderIsOpen()
	.verifyPriceDetailForMultipleSku(totalMRP, total_Discount, netPayable);
	}

}
