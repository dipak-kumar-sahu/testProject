package E_commerce.swag_labs;

import org.assertj.core.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class testCases {
    WebDriver driver;
    @BeforeMethod
    public void browser_setup(){
        driver=new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        driver.manage().window().maximize();

    }

    @Test
    public void addToCart(){
        elements e=PageFactory.initElements(driver, elements.class);
        e.username.sendKeys("standard_user");
        e.password.sendKeys("secret_sauce");
        e.login_button.click();

        e.backpack.click();
        e.addtocart.click();

        String cart_value=e.cart.getText();

        Assertions.assertThat(cart_value).isEqualTo("1");



    }

    @AfterMethod
    public void driver_close(){
        driver.quit();
    }

}
