package E_commerce.herokuapp;

import org.assertj.core.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Test;

import java.time.Duration;

public class login {
    WebDriver driver;

    @BeforeMethod
    public void brouser_setup(){
        driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/login");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
    }

    @Test
    public void login(){

        elements e= PageFactory.initElements(driver,elements.class);
        e.username.sendKeys("tomsmith");
        e.password.sendKeys("SuperSecretPassword!");
        e.button.click();
        String success=e.message.getText();
        Assertions.assertThat(success).containsIgnoringCase("You logged into a secure area!");
    }

    @AfterMethod
    public void driver_quit(){
        driver.quit();
    }


}
