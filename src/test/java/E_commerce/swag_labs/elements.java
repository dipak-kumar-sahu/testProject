package E_commerce.swag_labs;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class elements {
    @FindBy(xpath = "//input[@data-test='username']")
    public WebElement username;

    @FindBy(xpath = "//input[@data-test='password']")
    public WebElement password;

    @FindBy(xpath = "//input[@data-test='login-button']")
    public WebElement login_button;

    @FindBy(xpath = "//div[contains(text(), 'Backpack')]")
    public WebElement backpack;

    @FindBy(id = "add-to-cart")
    public WebElement addtocart;

    @FindBy(xpath = "//span[@data-test='shopping-cart-badge']")
    public WebElement cart;


}
