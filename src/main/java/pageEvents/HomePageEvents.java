package pageEvents;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import base.BaseTest;
import pageObjects.HomePageLocators;
import utils.ElementFetch;

public class HomePageEvents extends BaseTest{

	ElementFetch element = new ElementFetch();
	JavascriptExecutor js = (JavascriptExecutor) driver;
	
	
	/*
	 * To close cookie pop up on landing page
	 * Parameters : None
	 * Created By : Renu
	 */
	public HomePageEvents closeCookiePopUp()
	{
		logger.info("Start: Attempting to close the cookie notice section on the landing page.");
		highlightElement(element.getwebElement("XPATH", HomePageLocators.cookieCloseButton));
		element.getwebElement("XPATH", HomePageLocators.cookieCloseButton).click();
		logger.pass("Success: Cookie notice section was visible and has been closed.");
		return this;
	}
	
	
	/*
	 * To verify Nexxus logo
	 * Parameters : None
	 * Created By : Renu
	 */
	public HomePageEvents verifyNexxuslogo()
	{
		logger.info("Start: Verifying the presence of the Nexxus logo on the homepage.");
		waitForElementVisibility(element.getwebElement("XPATH", HomePageLocators.logo), 2000);
		element.getwebElement("XPATH", HomePageLocators.logo).isDisplayed();
		logger.pass("Success: Nexxus logo is visible on the homepage.");
		highlightElement(element.getwebElement("XPATH", HomePageLocators.logo));
		return this;
	}
	
	/*
	 * To verify Nexxus position
	 * Parameters : None
	 * Created By : Renu
	 */
	public HomePageEvents verifyNexxuslogoPosition()
	{
		logger.info("Verify Nexxus logo Position on homepage");
		highlightElement(element.getwebElement("XPATH", HomePageLocators.announcementBanner));
		verifyElement1BelowEl2(element.getwebElement("XPATH", HomePageLocators.logo), element.getwebElement("XPATH", HomePageLocators.announcementBanner));
		logger.pass("Nexxus logo is present below Announcement banner");
		verifyElement1BelowEl2(element.getwebElement("XPATH", HomePageLocators.navbar), element.getwebElement("XPATH", HomePageLocators.announcementBanner));
		logger.pass("Nexxus logo is present left to shop now menu link");
		return this;
	}
	
	/*
	 * Click Nexxus logo
	 * Parameters : None
	 * Created By : Renu
	 */
	public HomePageEvents clickNexxuslogo()
	{
		logger.info("Start: Click the Nexxus logo and verify it is clickable.");
		waitForPageLoad(3000);
		element.getwebElement("XPATH", HomePageLocators.logo).isDisplayed();
		element.getwebElement("XPATH", HomePageLocators.logo).click();
		logger.pass("Success: Clicked the Nexxus logo.");
		return this;
	}
	
	/*
	 * To verify homepage is getting displayed
	 * Parameters : None
	 * Created By : Renu
	 */
	public HomePageEvents verifyHomePage()
	{
		logger.info("Start: Verifying key icons (Account and Cart) on the Novology homepage.");
		waitForElementVisibility(element.getwebElement("XPATH", HomePageLocators.btnlogin), 2000);
		element.getwebElement("XPATH", HomePageLocators.btnlogin).isDisplayed();
		logger.pass("Success: Account icon is visible on the homepage.");
		highlightElement(element.getwebElement("XPATH", HomePageLocators.btnlogin));
		element.getwebElement("XPATH", HomePageLocators.btncart).isDisplayed();
		logger.pass("Success: Cart icon is visible on the homepage.");
		highlightElement(element.getwebElement("XPATH", HomePageLocators.btncart));
		captureScreenshot();
		return this;
	}
	
	
	/*
	 * To verify position of cart
	 * Parameters : None
	 * Created By : Renu
	 */
	public HomePageEvents verifyCartPosition()
	{
		logger.info("Verify Cart placement");
		element.getwebElement("XPATH", HomePageLocators.btncart).isDisplayed();
		logger.pass("Success: Cart icon is visible on the homepage.");
		verifyElement1LeftToEl2(element.getwebElement("XPATH", HomePageLocators.navbar), element.getwebElement("XPATH", HomePageLocators.btncart));
		logger.pass("Cart is present on right side of navbar");
		logger.pass("Success: cart placement is verified");
		return this;
	}
	
	/*
	 * To click on cart icon
	 * Parameters : None
	 * Created By : Renu
	 */
	public HomePageEvents clickCartIcon()
	{
		logger.info("Start: Click on Cart icon from navigation bar");
		highlightElement(element.getwebElement("XPATH", HomePageLocators.btncart));
		logger.pass("Success: Cart icon is visible on the homepage.");
		waitForElementToBeClickable(element.getwebElement("XPATH", HomePageLocators.btncart), 2000);
		element.getwebElement("XPATH", HomePageLocators.btncart).click();
		logger.pass("Success: Cart icon is clicked on the homepage.");
		return this;
	}
	
	
	/*
	 * To click on add to cart button from best seller section
	 * Parameters : sku data product ID 
	 * Created By : Renu
	 */
	public HomePageEvents clickOnATCforBestSeller(String skuDataProductID)
	{
		logger.info("Start: Click on add to cart button for any sku from best seller");
		scrollIntoView(element.getwebElement("XPATH", HomePageLocators.DynamicproductDetailSection.replace("{Dynamic}", skuDataProductID)));
		highlightElement(element.getwebElement("XPATH", HomePageLocators.btn_Dynamic_BestSellerATC.replace("{Dynamic}", skuDataProductID)));
		logger.pass("Success: sku is available");
		element.getwebElement("XPATH", HomePageLocators.DynamicproductDetailSection.replace("{Dynamic}", skuDataProductID)).click();
		waitForElementToBeClickable(element.getwebElement("XPATH", HomePageLocators.btn_Dynamic_BestSellerATC.replace("{Dynamic}", skuDataProductID)), 20);
		//clickJSElement(element.getwebElement("XPATH", HomePageLocators.btn_Dynamic_BestSellerATC.replace("{Dynamic}", skuDataProductID)));
		element.getwebElement("XPATH", HomePageLocators.btn_Dynamic_BestSellerATC.replace("{Dynamic}", skuDataProductID)).click();
		String skuName = element.getwebElement("XPATH", HomePageLocators.btn_Dynamic_BestSellerATC.replace("{Dynamic}", skuDataProductID)).getAccessibleName();
		logger.pass(skuName +"is Successfully added in the cart from home page best seller section" );
		captureScreenshot();
		return this;
	}
	
	/*
	 * To get product title from homepage 
	 * Parameters : skuDataProductID
	 * Created By : Renu
	 */
	public String getProductTitleFromBestSellers(String skuDataProductID)
	{
		logger.info("Start: Function to get product title from best seller");
		scrollIntoView(element.getwebElement("XPATH", HomePageLocators.DynamicproductDetailSection.replace("{Dynamic}", skuDataProductID)));
		waitForPageLoad(20);
		element.getwebElement("XPATH", HomePageLocators.DynamicproductDetailSection.replace("{Dynamic}", skuDataProductID)).isDisplayed();
		//waitForElementVisibility(element.getwebElement("XPATH", HomePageLocators.txt_Dynamic_BestsellerProductTitle.replace("{Dynamic}", skuDataProductID)), 20);
		element.getwebElement("XPATH", HomePageLocators.txt_Dynamic_BestsellerProductTitle.replace("{Dynamic}", skuDataProductID)).isDisplayed();
		highlightElement(element.getwebElement("XPATH", HomePageLocators.txt_Dynamic_BestsellerProductTitle.replace("{Dynamic}", skuDataProductID)));
		String productTitle = element.getwebElement("XPATH", HomePageLocators.txt_Dynamic_BestsellerProductTitle.replace("{Dynamic}", skuDataProductID)).getText();
		logger.pass("Success: retreive the product title from home page");
		logger.info("End: Function to get product title from shop by concern");
		return productTitle;
	}
	
	/*
	 * To verify the successful message after adding the sku in cart
	 * Parameters : NA
	 * Created By : Renu
	 */
	public HomePageEvents verifySuccessfullyAddedSkuMessage()
	{
		logger.info("Start: Verifying successful message after adding sku in cart");
		//waitForElementVisibility(element.getwebElement("XPATH", HomePageLocators.txt_itemAddedSuccessfullyMsg), 2000);
        highlightElement(element.getwebElement("XPATH", HomePageLocators.txt_itemAddedSuccessfullyMsg));
        element.getwebElement("XPATH", HomePageLocators.txt_itemAddedSuccessfullyMsg).isDisplayed();
        String message = element.getwebElement("XPATH", HomePageLocators.txt_itemAddedSuccessfullyMsg).getText();
        isSameText(message, "Item has been successfully added to the cart");
        logger.pass("Success: Successfully added sku in cart message is displayed ");
        captureScreenshot();
		return this;
	}
	
	/*
	 * To get MRP price of the sku present in shop by concern section 
	 * Parameters : skuDataProductID
	 * Created By : Renu
	 */
	public String getMRPOfSku(String skuDataProductID)
	{
		logger.info("Start: get mrp of the sku");
		String mrp = element.getwebElement("XPATH", HomePageLocators.txt_Dynamic_ProductMRP.replace("{Dynamic}", skuDataProductID)).getText();
		logger.pass("Successfully get the MRP of sku from homepage");
		logger.info("End: get mrp of the sku");
		return mrp;
	}
	
	
	/*
	 * To get SP price of the sku present in shop by concern section 
	 * Parameters : skuDataProductID
	 * Created By : Renu
	 */
	public String getSPOfSku(String skuDataProductID)
	{
		logger.info("Start: get Selling price of the sku");
		String skuSP = element.getwebElement("XPATH", HomePageLocators.txt_Dynamic_productSP.replace("{Dynamic}", skuDataProductID)).getText();
		logger.pass("Successfully get the Selling p of sku from homepage");
		logger.info("End: get Selling price of the sku");
		return skuSP;
	}
	
	
	public HomePageEvents clickAndAddSkuNavigatorTillSkuPresence(String skuDataProductID) throws InterruptedException
	{
		List<WebElement> dotList = element.getwebElements("XPATH", HomePageLocators.btn_ShopByConcernDotList);
		Thread.sleep(1000);
		for (int i = 0; i < 1; i++) {
		    scrollDown();
		    Thread.sleep(500);
		}
		for (int i = 0; i < dotList.size(); i++) {
			dotList.get(i).click();
	        Thread.sleep(1000);
	        scrollIntoView(element.getwebElement("XPATH", HomePageLocators.btn_Dynamic_BestSellerATC.replace("{Dynamic}", skuDataProductID)));
	        if(element.getwebElement("XPATH", HomePageLocators.btn_Dynamic_BestSellerATC.replace("{Dynamic}", skuDataProductID)).isDisplayed())
	        {
	        	System.out.println("Product is visible on dot index: " + i);
	        	clickOnATCforBestSeller(skuDataProductID);
	        	System.out.println("Clicked Add to Cart");
	            break;
	        }
	        else {
	            System.out.println("Product not visible on dot index: " + i);
		         }
	                                              }
		return this;
	}
	
	/*
	 * To get SP price of the sku present in shop by concern section 
	 * Parameters : skuCountFromCart
	 * Created By : Renu
	 */
	public HomePageEvents verifyCartIconCount_HomePage(int skuCountFromCart)
	{
		logger.info("Start: function to get and verify count on cart icon ");
		highlightElement(element.getwebElement("XPATH", HomePageLocators.txt_CartIconCount));
		String cartIconCount = element.getwebElement("XPATH", HomePageLocators.txt_CartIconCount).getText();
		Assert.assertEquals(cartIconCount, Integer.toString(skuCountFromCart),"Cart icon count mismatch");
		logger.pass("Cart icon count and sku added in cart is same");
		logger.info("End: function to get and verify count on cart icon ");
		return this;
	}
	
	
	/*
	 * To hover on navbar menu
	 * Parameters : headerOption
	 * Created By : Renu
	 */
	public HomePageEvents hoverNavbarHeaderMenu(String headerOption)
	{
		logger.info("Start: function to hover on navbar menu ");
		highlightElement(element.getwebElement("XPATH", HomePageLocators.lnk_DynamicNavHeaderMenu.replace("{Dynamic}", headerOption)));
		mouseHoverToElement(element.getwebElement("XPATH", HomePageLocators.lnk_DynamicNavHeaderMenu.replace("{Dynamic}", headerOption)));
		logger.info("End: function to hover on navbar menu ");
		return this;
	}
	
	
	/*
	 * To click on collection category under main header Menu
	 * Parameters : category
	 * Created By : Renu
	 */
	public HomePageEvents clickHeaderDropdownOptions(String category)
	{
		logger.info("Start: To click on collection pres ");
		highlightElement(element.getwebElement("XPATH", HomePageLocators.lnk_DynamicOurProducts.replace("{Dynamic}", category)));
		element.getwebElement("XPATH", HomePageLocators.lnk_DynamicOurProducts.replace("{Dynamic}", category)).click();
		String currentUrl = driver.getCurrentUrl();
		isSameText(currentUrl, "https://nexxus.in/collections/"+category.toLowerCase());
		logger.info("Start: To click on collection present under under product from navbar");
		return this;
	}
	
	
	/*
	 * This function will click on the product image which will redirect to product page
	 * Parameters : skuDataProductID
	 * Created By : Renu
	 */
	public HomePageEvents clickOnProductImage(String skuDataProductID)
	{
		logger.info("Start: To click on product image ");
		scrollIntoView(element.getwebElement("XPATH", HomePageLocators.img_DynamicProductImage.replace("{Dynamic}", skuDataProductID)));
		highlightElement(element.getwebElement("XPATH", HomePageLocators.img_DynamicProductImage.replace("{Dynamic}", skuDataProductID)));
		element.getwebElement("XPATH", HomePageLocators.img_DynamicProductImage.replace("{Dynamic}", skuDataProductID)).click();
		logger.pass("Successfully clicked on product tile");
		String currentUrl = driver.getCurrentUrl();
		containsText(currentUrl, "https://nexxus.in/products/");
		logger.info("Start: To click on product image ");
		return this;
	}
	
}
	

