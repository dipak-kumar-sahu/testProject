package E_commerce.assignment_34;

import org.apache.commons.io.filefilter.TrueFileFilter;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class charliePagination {
    WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
    public void browserSetup(){
        driver=new ChromeDriver();
        driver.get(System.getProperty("user.dir")+"/src/main/java/TheQAGuy007/AssignmentFiles/tableFilter.html");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
    }

    @Test
    public void charlie(){
        charlieVariables ch= PageFactory.initElements(driver,charlieVariables.class);
        ch.CharlieInput.sendKeys("Charlie");
        List<String>previousPage=new ArrayList<>();

        while (true){
            List<String>nameCharlie=new ArrayList<>();


            for (WebElement name: ch.names){
                nameCharlie.add(name.getText());
            }

            if (nameCharlie.equals(previousPage)) {
                break;
            }

            for (String charlie:nameCharlie){
                Assertions.assertThat(charlie).containsIgnoringCase("charlie");
            }
            System.out.println(nameCharlie);
            previousPage=nameCharlie;
            ch.nextButton.click();
        }


    }
    @AfterMethod
    public void driverClose(){
        driver.quit();
    }



}
