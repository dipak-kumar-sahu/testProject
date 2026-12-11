package E_commerce.assignment_33;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class chatVariables {
    @FindBy(xpath = "//button[@aria-label='Open chat']")
    public WebElement chatButton;

    @FindBy(xpath = "//button[contains(@data-test, 'find-product')]")
    public WebElement find_element;

    @FindBy(xpath = "//input[@name='userInput']")
    public WebElement Search;

    @FindBy(xpath = "//button[@data-test='chat-send']")
    public WebElement sendButton;

    @FindBy(xpath = "//div[@class='product-name']")
    List<WebElement> results;
}
