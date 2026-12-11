package DipakKumar.assignment_29;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import java.time.Duration;

public class iFrame {
    @Test
    public void iframetest(){
        ChromeDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(System.getProperty("user.dir")+"/src/main/java/TheQAGuy007/AssignmentFiles/iframes.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

        iFrameHomePage hp= PageFactory.initElements(driver, iFrameHomePage.class);

        driver.switchTo().frame(0);
        hp.iframe1.sendKeys("text for iframe 1");
        driver.switchTo().defaultContent();


        driver.switchTo().frame(1);
        hp.iframe1_1.sendKeys("Text for iframe 1.1");
        driver.switchTo().frame(0);
        hp.iframe1_2.sendKeys("Text for iframe 1.2");

    }
}
