package DipakKumar.assignment_36;

import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

public class windowHandling {
    WebDriver driver;

    @BeforeMethod
    public void browserSetup(){
        driver=new ChromeDriver();
        driver.get(System.getProperty("user.dir")+"/src/main/java/TheQAGuy007/AssignmentFiles/main.html");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
    }

    @Parameters("name")
    @Test
    public void handling(String name) {

        windowHomepage WH= PageFactory.initElements(driver, windowHomepage.class);

        String xpath="//a[contains(@href, '"+name+"')]";
        driver.findElement(By.xpath(xpath)).click();
        Set<String> windows1 = driver.getWindowHandles();
        ArrayList<String> ar1 = new ArrayList<>(windows1);
        driver.switchTo().window(ar1.get(1));
        String pageName=driver.getCurrentUrl();
        Assertions.assertThat(pageName).containsIgnoringCase(name);


        String tagName=WH.tagN.getTagName();
        String value=WH.tagN.getAttribute("type");
        System.out.println(tagName);

        if (tagName.contains("input") && value.contains("text")){
            WH.tagN.sendKeys("This is text Field");
        }
        else if (tagName.contains("button")) {
            WH.tagN.click();
        }
        else{
            WH.tagN.click();
        }


    }

    @AfterMethod
    public void browserQuit(){
        driver.quit();
    }


}
