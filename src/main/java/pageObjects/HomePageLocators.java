package pageObjects;

public interface HomePageLocators {

	
	String logo = "//sticky-header//div[@class='header__heading-logo-wrapper']/img[@alt='Nexxus Brand Logo']";
	String cookieCloseButton="//button[@id='onetrust-accept-btn-handler']";
	String announcementBanner = "//slideshow-component[@class='announcement-bar']";
	String navbar = "//sticky-header/header[contains(@class,header)]";
	String btnlogin = "//a[contains(@class,'header__icon--account')]";
	String btncart = "//a[@id='cart-icon-bubble']";
	String bestSellerSection = "//h2[@class='title inline-richtext h3' and contains(text(),BESTSELLERS)]/../..";
	String btn_Dynamic_BestSellerATC = "//h2[@class='title inline-richtext h3' and contains(text(),BESTSELLERS)]/../..//button[contains(@class,'quick-add__submit-{Dynamic}')]";
	String DynamicproductDetailSection = "//button[contains(@class,'quick-add__submit-{Dynamic}')]/ancestor::div[@class='card__content']/div[@class='card__information']";
	String txt_Dynamic_BestsellerProductTitle = "//button[contains(@class,'quick-add__submit-{Dynamic}')]/ancestor::div[@class='card__content']/div[@class='card__information']//h3/a";
	String txt_itemAddedSuccessfullyMsg = "//div[@id='product-update-alerts']";
	String txt_Dynamic_productSP = "//h2[text()='Shop by Concern']/parent::div/parent::section//button[@data-variant-id='{Dynamic}']/parent::div[@class='product-information-wrapper']//span[@class='product-tile-price']";
	String txt_Dynamic_ProductMRP = "//h2[text()='Shop by Concern']/parent::div/parent::section//button[@data-variant-id='{Dynamic}']/parent::div[@class='product-information-wrapper']//span[@class='product-tile-strikePrice']";
	String btn_ShopByConcernDotList = "//h2[text()='Shop by Concern']/parent::div/parent::section//div[@class='flickity-page-dots']/button";
	String txt_CartIconCount = "//div[@class='header__desktop__button']//cart-count";
	String lnk_ShopNavBar = "//nav[@class='header__menu']/hover-disclosure";
	String lnk_DynamicOurProducts = "//div[@id='MegaMenu-Content-2']/ul/li/ul/li/a[contains(.,'{Dynamic}')]";
	String lnk_DynamicNavHeaderMenu = "//nav[@class='header__inline-menu']/ul/li//span[text()='{Dynamic}']";
	String img_DynamicProductImage = "//input[@value='{Dynamic}']/ancestor::product-card[contains(@data-section-id,'featured_collection')]//div[@class='custom-media']/a";
}
