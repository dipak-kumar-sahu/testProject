package DipakKumar.assignment_29;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class iFrameHomePage {
    @FindBy(xpath = "//input[contains(@placeholder, 'Iframe 1')]")
    public WebElement iframe1;

    @FindBy(xpath = "//input[contains(@placeholder, 'Iframe 1.1')]")
    public WebElement iframe1_1;

    @FindBy(xpath = "//input[contains(@placeholder, 'Iframe 1.2')]")
    public WebElement iframe1_2;
}
