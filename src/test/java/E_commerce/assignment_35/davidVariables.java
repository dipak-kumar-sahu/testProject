package DipakKumar.assignment_35;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class davidVariables {
    @FindBy(xpath = "//input[@id='nameFilter']")
    public WebElement DavidInput;

    @FindBy(xpath = "//th[@data-col='age']//child::span")
    public WebElement sortButton;

    @FindBy(xpath = "//th[@data-col='age']")
    public WebElement sortAttribute;


}
