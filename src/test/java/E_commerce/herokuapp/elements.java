package E_commerce.herokuapp;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class elements {

    @FindBy(xpath = "//input[@name='username']")
    public WebElement username;

    @FindBy(xpath = "//input[@name='password']")
    public WebElement password;

    @FindBy(id = "flash")
    public WebElement message;

    @FindBy(className = "fa-sign-in")
    public WebElement button;

}
