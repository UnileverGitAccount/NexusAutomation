package pageEvents;

import org.openqa.selenium.JavascriptExecutor;

import base.BaseTest;
import pageObjects.CollectionPageLocators;
import pageObjects.HomePageLocators;
import utils.ElementFetch;

public class CollectionPageEvents extends BaseTest{

	ElementFetch element = new ElementFetch();
	JavascriptExecutor js = (JavascriptExecutor) driver;
	
	
	/*
	 * To click on add to cart 
	 * Parameters : skuDataVariantID
	 * Created By : Renu
	 */
	public CollectionPageEvents clickATCForParticularSku(String skuDataVariantID)
	{
		logger.info("Start: Click on add to cart button");
		scrollIntoView(element.getwebElement("XPATH", CollectionPageLocators.txt_DynamicSkuMRP.replace("{Dynamic}", skuDataVariantID)));
		highlightElement(element.getwebElement("XPATH", CollectionPageLocators.btn_DynamicAddToCart.replace("{Dynamic}", skuDataVariantID)));
		element.getwebElement("XPATH", CollectionPageLocators.btn_DynamicAddToCart.replace("{Dynamic}", skuDataVariantID)).click();
		waitForPageLoad(60);
		logger.pass("Ends: Clicked on add to cart button");
		return this;
	}
	
	
	/*
	 * To get MRP price of the sku present in collection page
	 * Parameters : skuDataProductID
	 * Created By : Renu
	 */
	public String getMRPOfSkuFromCollection(String skuDataProductID)
	{
		logger.info("Start: get mrp of the sku");
		//scrollDown();
		String mrp = element.getwebElement("XPATH", CollectionPageLocators.txt_DynamicSkuMRP.replace("{Dynamic}", skuDataProductID)).getText();
		logger.pass("Successfully get the MRP of sku from collection page");
		logger.info("End: get mrp of the sku");
		return mrp;
	}
	
	
	/*
	 * To get SP price of the sku present in collection page
	 * Parameters : skuDataProductID
	 * Created By : Renu
	 */
	public String getSPOfSkuFromCollection(String skuDataProductID)
	{
		logger.info("Start: get Selling price of the sku");
		String skuSP = element.getwebElement("XPATH", CollectionPageLocators.txt_DynamicSkuSP.replace("{Dynamic}", skuDataProductID)).getText();
		logger.pass("Successfully get the Selling p of sku from collection page");
		logger.info("End: get Selling price of the sku");
		return skuSP;
	}
}
