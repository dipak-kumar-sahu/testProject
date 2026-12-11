package DipakKumar.assignment_35;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

public class davidAgeOrder {
    WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
    public void browserSetup(String browser){
        if (browser.equalsIgnoreCase("chrome")){
            WebDriverManager.chromedriver().setup();
            driver=new ChromeDriver();
        }

        else if(browser.equalsIgnoreCase("firefox")){
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();
        }

        else{
        WebDriverManager.edgedriver().setup();
        driver = new EdgeDriver();
        }

        driver.get(System.getProperty("user.dir")+"/src/main/java/TheQAGuy007/AssignmentFiles/tableFilter.html");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
    }
    @Test
    public void davidAge(){
        davidVariables david= PageFactory.initElements(driver,davidVariables.class);
        david.DavidInput.sendKeys("David");

        Actions actions=new Actions(driver);
        actions.moveToElement(david.sortButton).click().perform();
        String sortOrder = david.sortAttribute.getAttribute("data-sort");
        Assertions.assertThat(sortOrder).containsIgnoringCase("asc");


        david.sortButton.click();
        sortOrder = david.sortAttribute.getAttribute("data-sort");
        Assertions.assertThat(sortOrder).containsIgnoringCase("desc");


    }
    @AfterMethod
    public void dricerQuit(){
        driver.quit();
    }

}
