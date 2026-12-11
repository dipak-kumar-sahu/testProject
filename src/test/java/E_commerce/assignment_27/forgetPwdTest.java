package E_commerce.assignment_27;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.IFactoryAnnotation;
import org.testng.annotations.Test;

import java.time.Duration;

public class forgetPwdTest {
    @Test
    public void forgetPwdTC(){
        ChromeDriver driver=new ChromeDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        E_commerce.assignment_27.homePage hp= PageFactory.initElements(driver, homePage.class);
        hp.signIn.click();

        E_commerce.assignment_27.loginPage lp=PageFactory.initElements(driver, loginPage.class);
        lp.password.click();

        E_commerce.assignment_27.forgotPassword fp=PageFactory.initElements(driver, forgotPassword.class);
        fp.email.sendKeys("hello@email.com");
        fp.button.click();
    }
}
