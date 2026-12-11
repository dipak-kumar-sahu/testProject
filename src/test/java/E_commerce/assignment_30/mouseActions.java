package E_commerce.assignment_30;

import org.assertj.core.api.Assertions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import javax.swing.*;
import java.time.Duration;

public class mouseActions {
    @Test
    public void mouseActionsAuto(){
        ChromeDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        driver.get(System.getProperty("user.dir")+"/src/main/java/TheQAGuy007/AssignmentFiles/mouseActions.html");

        Actions action =new Actions(driver);

        //leftclick
        mouseHomePage mouse = PageFactory.initElements(driver, mouseHomePage.class);
        mouse.leftClick.click();
        String text1=mouse.clickFeedback.getText();
        Assertions.assertThat(text1).contains(" Click detected");

        //doubleClick
        action.doubleClick(mouse.dblClick).build().perform();
        String text2=mouse.dblClickFeedback.getText();
        Assertions.assertThat(text2).contains("Double Click detected");

        //rightClick
        action.contextClick(mouse.rightClick).build().perform();
        String text3=mouse.rightClickFeedback.getText();
        Assertions.assertThat(text3).contains("Right Click detected");

        //mouseHover
        action.moveToElement(mouse.hoverBox).click().build().perform();
        String text4=mouse.hoverFeedback.getText();
        Assertions.assertThat(text4).contains("Mouse entered!");

        //holdBox
        action.clickAndHold(mouse.holdBox).build().perform();
        action.release().build().perform();
        String text5=mouse.holdBoxFeedback.getText();
        Assertions.assertThat(text5).contains("Hold released after");




    }
}
