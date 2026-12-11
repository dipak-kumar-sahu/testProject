package DipakKumar.assignment_34;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class charlieVariables {

    @FindBy(xpath = "//input[@id='nameFilter']")
    public WebElement CharlieInput;

    @FindBy(xpath = "//tbody[@id='tableBody']/tr/td[1]")
    List<WebElement> names;

    @FindBy(xpath = "//button[@id='nextPage']")
    public WebElement nextButton;
}
