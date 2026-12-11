package DipakKumar.assignment_33;

import DipakKumar.assignment_33.chatVariables;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class chatAutomation {
    ChromeDriver driver;
    @Test
    public void chatAuto(){
        driver=new ChromeDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

        chatVariables chat= PageFactory.initElements(driver, chatVariables.class);
        chat.chatButton.click();
        chat.find_element.click();
        chat.Search.sendKeys("hammer");
        chat.sendButton.click();

        List<String> search_results=new ArrayList<>();

        for (WebElement result: chat.results){
            search_results.add(result.getText());
        }

        for (String hammer:search_results){
            Assertions.assertThat(hammer).containsIgnoringCase("hammer");
        }
    }

    @AfterMethod
    public void quit(){
        driver.quit();
    }
}
