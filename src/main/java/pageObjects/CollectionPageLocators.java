package pageObjects;

public interface CollectionPageLocators {

	
	String btn_DynamicAddToCart = "//input[@value='{Dynamic}']/parent::div/button[@name='add']";
	String txt_DynamicSkuMRP = "//input[@value='{Dynamic}']/ancestor::div[@class='card__content']//s[contains(@class,'price-item--regular')]";
	String txt_DynamicSkuSP = "//input[@value='{Dynamic}']/ancestor::div[@class='card__content']//span[contains(@class,'price-item--sale')]";
	
	
	
	
}
