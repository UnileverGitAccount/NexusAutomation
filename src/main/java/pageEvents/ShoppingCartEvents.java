package pageEvents;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import base.BaseTest;
import pageObjects.ShoppingCartLocators;
import utils.ElementFetch;

public class ShoppingCartEvents  extends BaseTest{
	
	ElementFetch element = new ElementFetch();
	JavascriptExecutor js = (JavascriptExecutor) driver;
	
	
	/*
	 * To verify that cart is open
	 * Parameters : None
	 * Created By : Renu
	 */
	public ShoppingCartEvents verifyCartSliderIsOpen() throws InterruptedException
	{
		logger.info("Start: verify that after clicking on cart it is opening cart slider");
		Thread.sleep(5000);
		waitForElementVisibility(element.getwebElement("XPATH", ShoppingCartLocators.openCartSlider), 2000);
		element.getwebElement("XPATH", ShoppingCartLocators.openCartSlider).isDisplayed();
		element.getwebElement("XPATH", ShoppingCartLocators.cartHeading).isDisplayed();
		captureScreenshot();
		logger.pass("Success: Shopping cart is opened");
		captureScreenshot();
		element.getwebElement("XPATH", ShoppingCartLocators.btn_CloseCartSlider).isDisplayed();
		logger.pass("Closing button in cart slider is present");
		return this;
	}
	
	public ShoppingCartEvents closeCartDrawer()
	{
		logger.info("Start: Close the cart slider drawer");
		element.getwebElement("XPATH", ShoppingCartLocators.btn_CloseCartSlider).isDisplayed();
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.btn_CloseCartSlider));
		element.getwebElement("XPATH", ShoppingCartLocators.btn_CloseCartSlider).click();
		captureScreenshot();
		List<WebElement> skuList = element.getwebElements("XPATH", ShoppingCartLocators.openCartSlider);
		verifyElementNotDisplayed(skuList);
		logger.info("End: Close the cart slider drawer");
		return this;
	}
	
	/*
	 * To verify that after clicking on empty cart it is opening cart slider
	 * Parameters : None
	 * Created By : Renu
	 */
	public ShoppingCartEvents verifyEmptyOpenCartSlider() throws InterruptedException
	{
		logger.info("Start: verify that after clicking on cart it is opening cart slider");
		Thread.sleep(2000);
		waitForElementVisibility(element.getwebElement("XPATH", ShoppingCartLocators.openEmptyCartSlider), 2000);
		element.getwebElement("XPATH", ShoppingCartLocators.openEmptyCartSlider).isDisplayed();
		captureScreenshot();
		logger.pass("Success: Shopping cart is opened");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_EmptyCart));
		String cartTitle = element.getwebElement("XPATH", ShoppingCartLocators.txt_EmptyCart).getText();
		containsText(cartTitle, "Your cart is empty");
		captureScreenshot();
		element.getwebElement("XPATH", ShoppingCartLocators.btn_CloseCartSlider).isDisplayed();
		element.getwebElement("XPATH", ShoppingCartLocators.txtLoginTitleHaveAnAccount).isDisplayed();
		element.getwebElement("XPATH", ShoppingCartLocators.lnkLogin).isDisplayed();
		element.getwebElement("XPATH",ShoppingCartLocators.lnk_ContinueShopping).isDisplayed();
		element.getwebElement("XPATH",ShoppingCartLocators.lnk_ContinueShopping).click();
		Assert.assertEquals(driver.getCurrentUrl(), "https://nexxus.in/collections/all");
		driver.navigate().back();
		element.getwebElement("XPATH",ShoppingCartLocators.btncart).click();
		Thread.sleep(2000);
		element.getwebElement("XPATH", ShoppingCartLocators.lnkLogin).isDisplayed();
		element.getwebElement("XPATH", ShoppingCartLocators.lnkLogin).click();
		waitForPageLoad(10);
		Assert.assertEquals(driver.getCurrentUrl(), "https://nexxus.in/account/login");
		logger.pass("Closing button in cart slider is present");
		logger.info("Ending of verifyEmptyOpenCartSlider() function");
		return this;
	}
	
	/*
	 * To get and verify the cart count 
	 * Parameters : skuCount
	 * Created By : Renu
	 */
	public ShoppingCartEvents getAndVerifyCartCount(int skuCount)
	{
		logger.info("Start: get cart count and verify it");
		String cartCount = element.getwebElement("XPATH", ShoppingCartLocators.txt_cartCount).getText();
		if(skuCount>1)
		  isSameText(cartCount, ""+skuCount+" items");
		else if(skuCount==1)
			isSameText(cartCount, ""+skuCount+" item");
		logger.pass("Sku count present on cart is correct");
		logger.info("Ends: get cart count and verify it");
		return this;
	}
	
	
	/*
	 * To verify if same sku is added in cart or not
	 * Parameters : skuDataProductID, productTitle
	 * Created By : Renu
	 */
	public ShoppingCartEvents verifyAddedSkuInCart(String skuDataProductID, String productTitle)
	{
		logger.info("Start: verify that added sku in cart is same");
		waitForElementVisibility(element.getwebElement("XPATH", ShoppingCartLocators.txt_dynamic_CartProductTitle.replace("{Dynamic}", skuDataProductID)), 2000);
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_dynamic_CartProductTitle.replace("{Dynamic}", skuDataProductID)));
		String cartTitle=element.getwebElement("XPATH", ShoppingCartLocators.txt_dynamic_CartProductTitle.replace("{Dynamic}", skuDataProductID)).getText();
		isSameText(productTitle, cartTitle);
		logger.pass("Same sku is added in cart");
		captureScreenshot();
		logger.info("End: verify that added sku in cart is same");
		return this;
	}
	
	
	/*
	 * To get the mrp of sku in cart
	 * Parameters : skuDataProductID
	 * Created By : Renu
	 */
	public String getCartSkuMRP(String skuDataProductID) throws InterruptedException
	{
		logger.info("Start: get mrp price of sku from cart");
		Thread.sleep(2000);
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_dynamic_cartMRP.replace("{Dynamic}", skuDataProductID)));
		String cartSkuMRP=element.getwebElement("XPATH", ShoppingCartLocators.txt_dynamic_cartMRP.replace("{Dynamic}", skuDataProductID)).getText();
		System.out.println("cart sku mrp:" +cartSkuMRP.replaceAll("[^0-9]", ""));
		logger.info("End: get mrp price of sku from cart");
		return cartSkuMRP;
	}
	
	/*
	 * To get the sp of sku in cart
	 * Parameters : skuDataProductID
	 * Created By : Renu
	 */
	public String getCartSkuSP(String skuDataProductID) throws InterruptedException
	{
		logger.info("Start: get selling price of sku from cart");
		Thread.sleep(5000);
		waitForElementVisibility(element.getwebElement("XPATH", ShoppingCartLocators.txt_dynamic_cartSP.replace("{Dynamic}", skuDataProductID)), 50);
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_dynamic_cartSP.replace("{Dynamic}", skuDataProductID)));
		String cartSkuSP=element.getwebElement("XPATH", ShoppingCartLocators.txt_dynamic_cartSP.replace("{Dynamic}", skuDataProductID)).getText();
		logger.info("End: get selling price of sku from cart");
		return cartSkuSP;
	}
	
	
	/*
	 * To click in plus icon to increase the quantity
	 * Parameters : skuDataProductID
	 * Created By : Renu
	 */
	public ShoppingCartEvents clickOnQuantityIncrementIcon(String skuDataProductID) throws InterruptedException
	{
		logger.info("Start: Click on increment icon to update quantity");
		Thread.sleep(5000);
		waitForElementToBeClickable(element.getwebElement("XPATH", ShoppingCartLocators.btn_dynamic_QuantityUpdate.replace("{Dynamic}", skuDataProductID)), 5000);
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.btn_dynamic_QuantityUpdate.replace("{Dynamic}", skuDataProductID)));
		element.getwebElement("XPATH", ShoppingCartLocators.btn_dynamic_QuantityUpdate.replace("{Dynamic}", skuDataProductID)).click();
		captureScreenshot();
		logger.pass("Clicked on plus icon to increase the sku quantity");
		logger.info("End: Click on increment icon to update quantity");
		return this;
	}
	
	/*
	 * To click in plus icon to decrease the quantity
	 * Parameters : skuDataProductID
	 * Created By : Renu
	 */
	public ShoppingCartEvents clickOnQuantityDecreaseIcon(String skuDataProductID)
	{
		logger.info("Start: Click on minus icon to decrease quantity");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.btn_dynamic_DecreaseSkuQuantity.replace("{Dynamic}", skuDataProductID)));
		element.getwebElement("XPATH", ShoppingCartLocators.btn_dynamic_DecreaseSkuQuantity.replace("{Dynamic}", skuDataProductID)).click();
		captureScreenshot();
		logger.pass("Clicked on minus icon to decrease the sku quantity");
		logger.info("End: Click on minus icon to decrease quantity");
		return this;
	}
	
	/*
	 * To get sku quantity present in cart
	 * Parameters : skuDataProductID
	 * Created By : Renu
	 */
	public String getCartSkuQuantity(String skuDataProductID)
	{
		logger.info("Start: getting quantity of sku present in cart");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_dynamic_CartProductQuantity.replace("{Dynamic}", skuDataProductID)));
		String cartSkuQuantity=element.getwebElement("XPATH", ShoppingCartLocators.txt_dynamic_CartProductQuantity.replace("{Dynamic}", skuDataProductID)).getAttribute("value");
		logger.info("End: getting quantity of sku present in cart");
		return cartSkuQuantity;
	}
	
	/*
	 * To get sku title from cart
	 * Parameters : skuDataProductID 
	 * Created By : Renu
	 */
	public String getSkuNameFromCart(String SkuDataProductID)
	{
		String skuName = element.getwebElement("XPATH", ShoppingCartLocators.div_dynamic_CartItem.replace("{Dynamic}", SkuDataProductID)).getAttribute("data-item-title");
		return skuName;
	}
	
	/*
	 * To get caculated sku Selling price for N quantity
	 * Parameters : Selling price, sku Quantity
	 * Created By : Renu
	 */
	public int calculateSellingPrice(String SP, String Quantity)
	{
		logger.info("Start: calculating selling price for N quantity of sku ");
		int spValue = Integer.parseInt(SP.replace("₹", ""));
		int qtyValue = Integer.parseInt(Quantity);
		int total_SP = spValue * qtyValue;
		captureScreenshot();
		logger.info("End: calculating selling price ");
		return total_SP;
	}
	
	
	/*
	 * To get caculated sku Selling price for N quantity
	 * Parameters : IncreasedSP, OriginalSP, decreasedQuantity
	 * Created By : Renu
	 */
	public int calculateSellingPriceForReducingQty(String IncreasedSP,String OriginalSP, String decreasedQuantity)
	{
		logger.info("Start: calculating selling price for N quantity of sku when for decreasing quantity ");
		int spIncreasedValue = Integer.parseInt(IncreasedSP.replace("₹", "").replace(" ", ""));
		int spOriginalValue = Integer.parseInt(OriginalSP.replace("₹", "").replace(" ", ""));
		int qtyValue = Integer.parseInt(decreasedQuantity);
		int total_SP = spIncreasedValue - (spOriginalValue*qtyValue);
		captureScreenshot();
		logger.info("End: calculating selling price ");
		return total_SP;
	}
	
	
	/*
	 * To get caculated sku MRP for N quantity
	 * Parameters : mrpValue price, sku Quantity
	 * Created By : Renu
	 */
	public int calculateMRPPrice(String MRP, String Quantity)
	{
		logger.info("Start: calculating MRP price for N quantity of sku ");
		int mrpValue = Integer.parseInt(MRP.replace("₹", ""));
		int qtyValue = Integer.parseInt(Quantity);
		int total_MRP = mrpValue * qtyValue;
		captureScreenshot();
		logger.info("End: calculating MRP price ");
		return total_MRP;
	}
	
	
	/*
	 * To get caculated sku Mrp price for N quantity
	 * Parameters : IncreasedMRP, OriginalMRP, decreasedQuantity
	 * Created By : Renu
	 */
	public int calculateMRPPriceForReducingQty(String IncreasedMRP,String OriginalMRP, String decreasedQuantity)
	{
		logger.info("Start: calculating MRP price for N quantity of sku when for decreasing quantity ");
		int mrpIncreasedValue = Integer.parseInt(IncreasedMRP.replace("₹", ""));
		int mrpOriginalValue = Integer.parseInt(OriginalMRP.replace("₹", "").replace(" ", ""));
		int qtyValue = Integer.parseInt(decreasedQuantity);
		int total_MRP = mrpIncreasedValue - (mrpOriginalValue*qtyValue);
		captureScreenshot();
		logger.info("End: calculating MRP price ");
		return total_MRP;
	}

	
	/*
	 * To get caculated sku discont for N quantity
	 * Parameters : mrpValue price, selling price, Quantity
	 * Created By : Renu
	 */
	public int calculateDiscountPrice(String MRP, String SP, String Quantity)
	{
		logger.info("Start: calculating discount price for given mrp and sp for N quantity");
		int mrpValue = Integer.parseInt(MRP.replace("₹", ""));
		int spValue = Integer.parseInt(SP.replace("₹", ""));
		int qtyValue = Integer.parseInt(Quantity);
		int DiscountForSingleProduct = mrpValue - spValue;
		int DiscountForNQuantity = DiscountForSingleProduct * qtyValue;
		captureScreenshot();
		logger.info("End: calculating discount price for given mrp and sp for N quantity");
		return DiscountForNQuantity;
	}
	
	
	/*
	 * To verify that after reaching maximum limit it should show message 
	 * Parameters : NA
	 * Created By : Renu
	 */
	public ShoppingCartEvents verifyCartMaxQuantityMessageisPresent()
	{
		logger.info("Start: verify that message for reaching maximum limit is present");
		captureScreenshot();
		String maxLimitMsg=element.getwebElement("XPATH", ShoppingCartLocators.txt_CartErrorMessageMaxLimit).getText();
		isSameText(maxLimitMsg, "Limit reached! You can add up to 5 units only.");
		logger.info("End: verify that message for reaching maximum limit is present");
		return this;
		
	}
	
	
	/*
	 * To verify delete icon in cart for respective sku should be present 
	 * Parameters : skuDataProductID for which delete icon needs to verify
	 * Created By : Renu
	 */
	public ShoppingCartEvents verifyDeleteIconPresence(String skuDataProductID)
	{
		logger.info("Start: verify that delete icon should be present for respective sku");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.btn_dynamic_RemoveItem.replace("{Dynamic}", skuDataProductID)));
		captureScreenshot();
		if(element.getwebElement("XPATH", ShoppingCartLocators.btn_dynamic_RemoveItem.replace("{Dynamic}", skuDataProductID)).isDisplayed())
		{
			logger.pass("Delete or Remove sku icon is present");
		}
		else
			logger.fail("Delete or Remove sku icon is not present");
		logger.info("Ends: verify that delete icon should be present for respective sku");
		return this;
	}

	/*
	 * To click on delete icon for single sku 
	 * Parameters : skuDataProductID for which delete icon needs to verify
	 * Created By : Renu
	 */
	public ShoppingCartEvents clickDeleteIconSkuFunctionality(String skuDataProductID)
	{
		logger.info("Start: Click on delete icon and verify that sku should get removed from the cart");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.btn_dynamic_RemoveItem.replace("{Dynamic}", skuDataProductID)));
		element.getwebElement("XPATH", ShoppingCartLocators.btn_dynamic_RemoveItem.replace("{Dynamic}", skuDataProductID)).click();
		logger.info("Ends: Click on delete icon and verify that sku should get removed from the cart");
		return this;
	}
	
	
	/*
	 * To validate that deleted sku should not be present in cart
	 * Parameters : skuDataProductID for which delete icon needs to verify
	 * Created By : Renu
	 */
	public ShoppingCartEvents verifyDeletedSkuShouldNotPresent(String skuName, String deletedSkuDataProductID)
	{
		logger.info("Start: Verify that deleted sku should not be present in cart");
		List<WebElement> skuList = element.getwebElements("XPATH", ShoppingCartLocators.div_dynamic_CartItem.replace("{Dynamic}", deletedSkuDataProductID));
		 Assert.assertTrue(skuList.isEmpty(), "Deleted SKU '" + skuName + "' is still present in cart!");
		logger.info("Ends: Verify that deleted sku should not be present in cart");
		return this;
	}

	
	/*
	 * To verify presence of offer nudge
	 * Parameters : NA
	 * Created By : Renu
	 */
	public ShoppingCartEvents verifyOfferNudgePresence(String skuSP, String offerPrice)
	{
		logger.info("Start: To verify that offer nudge should be present in cart after adding sku");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_offerNudge));
		element.getwebElement("XPATH", ShoppingCartLocators.txt_offerNudge).isDisplayed();
		int remainingPrice = Integer.parseInt(offerPrice)-Integer.parseInt(skuSP.replaceAll("[^0-9]", ""));
		String offerNudgeMessage = element.getwebElement("XPATH", ShoppingCartLocators.txt_offerNudge).getText();
		Assert.assertEquals(offerNudgeMessage, "Shop For ₹"+Integer.toString(remainingPrice) +" more & get a Free mini of your choice!");
		logger.pass("Offer Nudge is present");
		logger.info("Ends: To verify that offer udge should be present in cart after adding sku");
		return this;
	}
	
	
	/*
	 * To verify details of cart item
	 * Parameters : deletedSkuDataProductID
	 * Created By : Renu
	 */
	public ShoppingCartEvents verifyCartItemDetails(String deletedSkuDataProductID)
	{
		logger.info("Start: verify cart item details");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.div_dynamic_CartItem.replace("{Dynamic}", deletedSkuDataProductID)));
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.img_dynamic_cartSkuImage.replace("{Dynamic}", deletedSkuDataProductID)));
		element.getwebElement("XPATH", ShoppingCartLocators.img_dynamic_cartSkuImage.replace("{Dynamic}", deletedSkuDataProductID)).isDisplayed();
		logger.pass("Added Sku image is present");
		String skuTitle = getSkuNameFromCart(deletedSkuDataProductID);
		Assert.assertTrue(!(skuTitle.isEmpty()), skuTitle + "is not present" );
		logger.pass("Added Sku title is present");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.btn_dynamic_RemoveItem.replace("{Dynamic}", deletedSkuDataProductID)));
		element.getwebElement("XPATH", ShoppingCartLocators.btn_dynamic_RemoveItem.replace("{Dynamic}", deletedSkuDataProductID)).isDisplayed();
		logger.pass("Added Sku remove icon is present");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.btn_dynamic_cartQuantity.replace("{Dynamic}", deletedSkuDataProductID)));
		element.getwebElement("XPATH", ShoppingCartLocators.btn_dynamic_cartQuantity.replace("{Dynamic}", deletedSkuDataProductID)).isDisplayed();
		logger.pass("Added Sku update quantity field is present");
		captureScreenshot();
		logger.info("Ends: verify cart item details");
		return this;
	}
	
	
	/*
	 * To click on checkout button
	 * Parameters : NA
	 * Created By : Renu
	 */
	public ShoppingCartEvents clickAndVerifyCheckoutButton()
	{
		logger.info("Start: Click on checkout button function");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.btn_Checkout));
		element.getwebElement("XPATH", ShoppingCartLocators.btn_Checkout).isDisplayed();
		captureScreenshot();
		logger.info("Checkout in cart is present");
		element.getwebElement("XPATH", ShoppingCartLocators.btn_Checkout).click();
		String currentURL = driver.getCurrentUrl();
		containsText(currentURL, "https://nexxus.in/checkouts");
		logger.info("Ends: Click on checkout button function");
		return this;
	}

	/*
	 * To verify price detail for single sku
	 * Parameters : SubTotal,NetPayable
	 * Created By : Renu
	 */
	public ShoppingCartEvents verifyPriceDetailSection(String SubTotal, String NetPayable)
	{
		logger.info("Start: Verifying price detail section");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_PriceDetailHeading));
		isSameText(element.getwebElement("XPATH", ShoppingCartLocators.txt_PriceDetailHeading).getText(), "PRICE DETAILS");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_Subtotalheading));
		containsText(element.getwebElement("XPATH", ShoppingCartLocators.txt_Subtotalheading).getText(), "Sub Total");
		logger.pass("Heading sub total is present");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_SubtotalPrice));
		isSameText(element.getwebElement("XPATH", ShoppingCartLocators.txt_SubtotalPrice).getText().replaceAll("[^0-9]", ""), SubTotal);
		logger.pass("Sub total price is present");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_DiscountHeading));
		isSameText(element.getwebElement("XPATH", ShoppingCartLocators.txt_DiscountHeading).getText(), "Discount");
		logger.pass("Heading discount is present");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_DiscountPrice));
		int discount = Integer.valueOf(SubTotal.replaceAll("[^0-9]", ""))-Integer.valueOf(NetPayable.replaceAll("[^0-9]", ""));
		isSameText(element.getwebElement("XPATH", ShoppingCartLocators.txt_DiscountPrice).getText(), "-₹ "+Integer.toString(discount));
		logger.pass("Discount price is present");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_DeliveryChargesHeading));
		isSameText(element.getwebElement("XPATH", ShoppingCartLocators.txt_DeliveryChargesHeading).getText(), "Delivery Charges");
		logger.pass("Delivery charges heading is present");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_DeliveryFeePrice));
		//isSameText(element.getwebElement("XPATH", ShoppingCartLocators.txt_DeliveryFeePrice).getText(), " FREE ");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_NetPayableHeading));
		isSameText(element.getwebElement("XPATH", ShoppingCartLocators.txt_NetPayableHeading).getText(), "NET PAYABLE");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_NetPayablePrice));
		isSameText(element.getwebElement("XPATH", ShoppingCartLocators.txt_NetPayablePrice).getText(), NetPayable);
		logger.pass("Net Payable price is present");
		captureScreenshot();
		logger.info("End: Verifying price detail section");
		return this;
	}
	
	/*
	 * To verify price detail for multiple skus
	 * Parameters : SubTotal(MRP),discount,NetPayable
	 * Created By : Renu
	 */
	public ShoppingCartEvents verifyPriceDetailForMultipleSku(int SubTotal, int discount, int NetPayable)
	{
		logger.info("Start: Verifying price detail section");
		mouseHoverToElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_PriceDetailHeading));
		scrollIntoView(element.getwebElement("XPATH", ShoppingCartLocators.txt_PriceDetailHeading));
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_PriceDetailHeading));
		isSameText(element.getwebElement("XPATH", ShoppingCartLocators.txt_PriceDetailHeading).getText(), "PRICE DETAILS");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_Subtotalheading));
		String formattedSubTotalAmount = "₹ " + String.format("%,d", SubTotal);
		containsText(element.getwebElement("XPATH", ShoppingCartLocators.txt_Subtotalheading).getText(), "Sub Total");
		logger.pass("Heading sub total is present");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_SubtotalPrice));
		isSameText(element.getwebElement("XPATH", ShoppingCartLocators.txt_SubtotalPrice).getText(), formattedSubTotalAmount);
		logger.pass("Sub total price is present");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_DiscountHeading));
		isSameText(element.getwebElement("XPATH", ShoppingCartLocators.txt_DiscountHeading).getText(), "Discount");
		logger.pass("Heading discount is present");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_DiscountPrice));
		isSameText(element.getwebElement("XPATH", ShoppingCartLocators.txt_DiscountPrice).getText(), "-₹ "+Integer.toString(discount));
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_DeliveryFeePrice));
		containsText(element.getwebElement("XPATH", ShoppingCartLocators.txt_DeliveryFeePrice).getText(), "FREE");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_NetPayableHeading));
		isSameText(element.getwebElement("XPATH", ShoppingCartLocators.txt_NetPayableHeading).getText(), "NET PAYABLE");
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.txt_NetPayablePrice));
		String formattedNetPayable = "₹ " + String.format("%,d", NetPayable);
		isSameText(element.getwebElement("XPATH", ShoppingCartLocators.txt_NetPayablePrice).getText(), formattedNetPayable);
		logger.pass("Net Payable price is present");
		captureScreenshot();
		logger.info("End: Verifying price detail section");
		return this;
	}
	
	
	public String getFreeBieMrp()
	{
		logger.info("Start: get free bie price from cart");
		waitForElementVisibility(element.getwebElement("XPATH", ShoppingCartLocators.freeBieMrp), 40);
		highlightElement(element.getwebElement("XPATH", ShoppingCartLocators.freeBieMrp));
		String freebieMRP =  element.getwebElement("XPATH", ShoppingCartLocators.freeBieMrp).getText();
		logger.info("End: get free bie price from cart");
		return freebieMRP;
	}
}
