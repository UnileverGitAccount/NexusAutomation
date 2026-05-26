package pageEvents;

import org.openqa.selenium.JavascriptExecutor;

import base.BaseTest;
import pageObjects.ProductDetailPageLocator;
import utils.ElementFetch;

public class ProductPageEvents extends BaseTest{

	

	ElementFetch element = new ElementFetch();
	JavascriptExecutor js = (JavascriptExecutor) driver;
	
	
	/*
	 * To close cookie pop up on landing page
	 * Parameters : None
	 * Created By : Renu
	 */
	public ProductPageEvents clickOnAddToCartButton_ProductPage(String skuDataProductID)
	{
		logger.info("Start: click on add to cart button on any sku");
		highlightElement(element.getwebElement("XPATH", ProductDetailPageLocator.btn_DynamicATC.replace("{Dynamic}", skuDataProductID)));
		element.getwebElement("XPATH", ProductDetailPageLocator.btn_DynamicATC.replace("{Dynamic}", skuDataProductID)).click();
		logger.pass("Success: Clicked on add to cart button");
		logger.info("Ends: click on add to cart button on any sku");
		return this;
	}
	
	/*
	 * To get MRP price of the sku present in product detail page
	 * Parameters : skuDataProductID
	 * Created By : Renu
	 */
	public String getMRPOfSkuFromProductDetail(String skuDataProductID)
	{
		logger.info("Start: get mrp of the sku");
		highlightElement(element.getwebElement("XPATH", ProductDetailPageLocator.txt_DynamicMrp.replace("{Dynamic}", skuDataProductID)));
		String mrp = element.getwebElement("XPATH", ProductDetailPageLocator.txt_DynamicMrp.replace("{Dynamic}", skuDataProductID)).getText();
		logger.pass("Successfully get the MRP of sku from product detail page");
		logger.info("End: get mrp of the sku");
		return mrp;
	}
	
	
	/*
	 * To get SP price of the sku present in product detail page
	 * Parameters : skuDataProductID
	 * Created By : Renu
	 */
	public String getSPOfSkuFromProductDetail(String skuDataProductID)
	{
		logger.info("Start: get Selling price of the sku");
		highlightElement(element.getwebElement("XPATH", ProductDetailPageLocator.txt_DynamicSP.replace("{Dynamic}", skuDataProductID)));
		String skuSP = element.getwebElement("XPATH", ProductDetailPageLocator.txt_DynamicSP.replace("{Dynamic}", skuDataProductID)).getText();
		logger.pass("Successfully get the Selling price of sku from product detail page");
		logger.info("End: get Selling price of the sku");
		return skuSP;
	}
	
	
}
