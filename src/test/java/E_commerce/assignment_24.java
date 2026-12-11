package DipakKumar;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class assignment_24 {
    public static void main(String[] args) {
        ChromeDriver driver=new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://practice.expandtesting.com/dropdown");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        Select dropdown1=new Select(driver.findElement(By.xpath("//select[@id='dropdown']")));
        dropdown1.selectByIndex(1);

        Select dropdown2=new Select(driver.findElement(By.cssSelector("select.form-control")));
        dropdown2.selectByValue("100");

        Select dropdown3=new Select(driver.findElement(By.cssSelector("select#country")));
        dropdown3.selectByVisibleText("Georgia");



    }
}
