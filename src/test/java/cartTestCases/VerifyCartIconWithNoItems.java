package cartTestCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.ShoppingCartEvents;

public class VerifyCartIconWithNoItems extends BaseTest{

	HomePageEvents homepage = new HomePageEvents();
	ShoppingCartEvents shoppingcart = new ShoppingCartEvents();
	
	
	
	@Test
	public void verifyCartWhenNoItemPresent() throws InterruptedException
	{
	String message = "<b style='color:green;'>Given:</b> The user navigates to the Nexxus home page <br>"
	               + "<b style='color:green;'>When:</b>  The home page loads successfully <br>"
	               + "<b style='color:green;'>Then:</b> verify cart icon is present <br>"
	               + "<b style='color:green;'>And:</b> verify cart icon placement<br>"
	               + "<b style='color:green;'>Then:</b> Click on cart icon <br>"
	               + "<b style='color:green;'>And:</b> verify that Cart should show \"Your cart is empty\" message.<br>"
	               + "<b style='color:green;'>Then:</b> A link of \"Continue shopping\" which should redirect to collection page<br>"
	               + "<b style='color:green;'>And:</b> verify that cart should Should display Have an account?\r\n"
	               + "     Log in to check out faster.<br>"
	               + "<b style='color:green;'>And:</b> verify Log in should be linked with \"https://nexxus.in/account/login\"<br>";
	logger.info(message);
	homepage.verifyNexxuslogo()
	.closeCookiePopUp()
	.verifyHomePage()
	.verifyNexxuslogoPosition()
	.verifyCartPosition()
	.clickCartIcon();
	shoppingcart.verifyEmptyOpenCartSlider();
	}
	
}
