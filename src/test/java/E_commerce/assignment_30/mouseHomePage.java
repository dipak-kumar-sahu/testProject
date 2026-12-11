package DipakKumar.assignment_30;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class mouseHomePage {
    @FindBy(xpath = "//div[@id='clickBox']")
    public WebElement leftClick;

    @FindBy(xpath = "//div[@id='clickFeedback']")
    public WebElement clickFeedback;

    @FindBy(xpath = "//div[@id='dblClickBox']")
    public WebElement dblClick;

    @FindBy(xpath = "//div[@id='dblClickFeedback']")
    public WebElement dblClickFeedback;

    @FindBy(xpath = "//div[@id='rightClickBox']")
    public WebElement rightClick;

    @FindBy(xpath = "//div[@id='rightClickFeedback']")
    public WebElement rightClickFeedback;

    @FindBy(xpath = "//div[@id='hoverBox']")
    public WebElement hoverBox;

    @FindBy(xpath = "//div[@id='hoverFeedback']")
    public WebElement hoverFeedback;

    @FindBy(xpath = "//div[@id='holdBox']")
    public WebElement holdBox;

    @FindBy(xpath = "//div[@id='holdFeedback']")
    public WebElement holdBoxFeedback;



}
