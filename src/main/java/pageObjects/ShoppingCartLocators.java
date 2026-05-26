package pageObjects;

public interface ShoppingCartLocators {

	
	String openEmptyCartSlider = "//cart-drawer[@class='drawer is-empty animate active']|//cart-drawer[@class='drawer animate active is-empty']";
	String openCartSlider = "//cart-drawer[@class='drawer animate active']";
	String cartHeading = "//cart-drawer[@class='drawer animate active']//h2[text()='Your Bag']";
	String btn_CloseCartSlider = "//button[@class='drawer__close']";
	String txt_EmptyCart = "//cart-drawer[@class='drawer is-empty animate active']//h2[text()='Your cart is empty']|//cart-drawer[@class='drawer animate active is-empty']//h2[text()='Your cart is empty']";
	String lnk_ContinueShopping = "//cart-drawer[@class='drawer is-empty animate active']//div[@class='drawer__inner-empty']//a[contains(text(),'Continue shopping')]|//cart-drawer[@class='drawer animate active is-empty']//a[contains(text(),'Continue shopping')]";
	String txtLoginTitleHaveAnAccount = "//cart-drawer[@class='drawer is-empty animate active']//div[@class='drawer__inner-empty']//p[text()='Have an account?']|//cart-drawer[@class='drawer animate active is-empty']//div[@class='drawer__inner-empty']//p[text()='Have an account?']";
	String lnkLogin = "//cart-drawer[@class='drawer is-empty animate active']//div[@class='drawer__inner-empty']//p/a[text()='Log in']|//cart-drawer[@class='drawer animate active is-empty']//div[@class='drawer__inner-empty']//p/a[text()='Log in']";
	String btncart = "//a[@id='cart-icon-bubble']";
	String freeBieMrp = "//div[contains(@class,'freebie-container')]//span[@class='custom-compare-at-price']";
	
	String txt_cartCount = "//cart-drawer[contains(@class,'is-open')]/collapsible-elements//h3/cart-count";
	String txt_dynamic_CartProductTitle = "//cart-drawer[@class='drawer animate active']//div[@data-variant-id='{Dynamic}']//div[@class='cart-item__details']/a";
	String btn_dynamic_QuantityUpdate = "//cart-drawer[contains(@class,'is-open')]/collapsible-elements//button[@class='cart__quantity-plus' and @data-productitem-id='{Dynamic}']";
	String btn_dynamic_DecreaseSkuQuantity = "//cart-drawer[contains(@class,'is-open')]/collapsible-elements//button[@class='cart__quantity-minus' and @data-productitem-id='{Dynamic}']";
	String btn_dynamic_CartQuantityField = "//cart-drawer[contains(@class,'is-open')]/collapsible-elements//input[@class='cart__quantity-field' and @data-productitem-id='{Dynamic}']";
	String txt_dynamic_cartMRP = "//div[@data-variant-id='{Dynamic}']//span[@class='mrp-text-and-compare-at-price']/span[@class='custom-compare-at-price']";
	String txt_dynamic_cartSP = "//div[@data-variant-id='{Dynamic}']//span[@class='custom-selling-price']";
	String txt_dynamic_CartProductQuantity = "//input[@class='cart__quantity-field' and @data-productitem-id='{Dynamic}']";
	String txt_CartErrorMessageMaxLimit = "//cart-drawer[contains(@class,'is-open')]/collapsible-elements//p[@class='cart-items-error' and @style='display: flex;']";
	String btn_dynamic_RemoveItem = "//div[@data-variant-id='{Dynamic}']//cart-remove-button";
	String txt_offerNudge = "//div[@class='freebie-offer-message_wrapper']/div/span[@class='offer-message__default-message']";
	String div_dynamic_CartItem = "//cart-drawer[contains(@class,'is-open')]/collapsible-elements//a[@class='cart__item__remove' and @data-productitem-id='{Dynamic}']/parent::div";
	String img_dynamic_cartSkuImage = "//cart-drawer[contains(@class,'is-open')]/collapsible-elements//a[@class='cart__item__remove' and @data-productitem-id='{Dynamic}']/parent::div/div[@class='cart__item__image']";
	String btn_dynamic_cartQuantity = "//cart-drawer[contains(@class,'is-open')]/collapsible-elements//a[@class='cart__item__remove' and @data-productitem-id='{Dynamic}']/parent::div//div[@class='cart__quantity-counter']/div";
	String btn_Checkout = "//cart-drawer[@class='drawer animate active']//button[@id='CartDrawer-Checkout']";
	String txt_PriceDetailHeading = "//div[@id='CartDrawerPriceBreakUp']//h2[text()='Price Details']";
	String txt_Subtotalheading = "//div[@id='CartDrawerPriceBreakUp']//span[contains(@class,'sub-total-text')]";
	String txt_SubtotalPrice = "//div[@id='CartDrawerPriceBreakUp']//span[contains(@class,'sub-total-price')]";
	String txt_DiscountHeading = "//div[@id='CartDrawerPriceBreakUp']//span[contains(@class,'discount-text')]";
	String txt_DiscountPrice = "//div[@id='CartDrawerPriceBreakUp']//span[contains(@class,'discount-price')]";
	String txt_DeliveryChargesHeading = "//div[@id='CartDrawerPriceBreakUp']//span[contains(@class,'delivery-charges-text')]";
	String txt_DeliveryFeePrice = "//div[@id='CartDrawerPriceBreakUp']//div[contains(@class,'free-text-and-delivery-charges-price')]";
	String txt_NetPayableHeading = "//div[@id='CartDrawerPriceBreakUp']//h2[text()='Net Payable']";
	String txt_NetPayablePrice = "//div[@id='CartDrawerPriceBreakUp']//h2[@class='h2 cart-drawer__net-price-amount']";
	
	
}
