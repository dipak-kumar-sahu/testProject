package E_commerce.assignment_32;

import org.assertj.core.api.Assertions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class loadingPage {
    ChromeDriver driver;
    @Test
    public void loadingPage(){
        System.out.println(driver);
        driver=new ChromeDriver();
        System.out.println(driver);
        driver.get(System.getProperty("user.dir")+"/src/main/java/TheQAGuy007/AssignmentFiles/loading.html");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

        loadingPageVariable lpv= PageFactory.initElements(driver, loadingPageVariable.class);
        lpv.button.click();

        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(6000));
        wait.until(ExpectedConditions.visibilityOf(lpv.success));

        String timer=lpv.text.getText();
        Assertions.assertThat(timer.contains("Loaded in"));
    }

    @AfterMethod
    public void postCondition(){
        driver.quit();
    }
}
