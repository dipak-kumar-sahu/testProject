package E_commerce.assignment_28;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class dropdownVariables {
    @FindBy(className = "form-select")
    public WebElement dropdown;

    @FindBy(className = "card-title")
    public WebElement productName;

    @FindBy(xpath = "//span[@data-test='product-price']")
    public WebElement productPrice;

    @FindBy(xpath = "//span[contains(@class, 'co2-letter active rating')]")
    public WebElement co2Rating;
}
