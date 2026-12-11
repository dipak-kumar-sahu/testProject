package E_commerce.assignment_27;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class forgotPassword {
    @FindBy(id = "email")
    public WebElement email;

    @FindBy(xpath = "//input[@type='submit']")
    public WebElement button;
}
