package pageObjects;

public interface ProductDetailPageLocator {

	String txt_DynamicMrp = "//input[@value='{Dynamic}']/ancestor::div[@class='PDP-page-width']//div[@class='price__container']//s[contains(@class,'price-item--regular')]";
	String txt_DynamicSP = "//input[@value='{Dynamic}']/ancestor::div[@class='PDP-page-width']//div[@class='price__container']//span[contains(@class,'price-item--sale')]";
	String btn_DynamicATC = "//input[@value='{Dynamic}']/parent::form/div[@class='product-form__buttons ']//button[contains(@id,'ProductSubmitButton')]";



}
