package checkoutTestCases;

import org.testng.annotations.Test;

import base.BaseTest;

public class VerifyConsentStatement extends BaseTest{
	
	
	
	@Test
	public void verifyCheckoutPageConsentStatement() throws InterruptedException
	{
	String message = "<b style='color:green;'>Given:</b> The user navigates to the Novology home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b>  Add any sku from home page <br>"
	               + "<b style='color:green;'>And:</b>   Verify success message should display \"Item has been successfully updated in the cart\" <br>"
	               + "<b style='color:green;'>Then:</b>  Click on Cart icon<br>"
	               + "<b style='color:green;'>And:</b>   Verify image of the sku should be present<br>"
	               + "<b style='color:green;'>And:</b>   Click on Checkout CTA<br>"
	               + "<b style='color:green;'>Then:</b>  Verify Consent statement should be present below email field<br>"
	               + "<b style='color:green;'>And:</b>   Verify By default consent checkbox should be unchecked<br>"
	               + "<b style='color:green;'>And:</b>   Verify Consent checkbox should be an optional field<br>";
	logger.info(message);
	
	}

}
