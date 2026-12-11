package DipakKumar;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class assignment_25 {
    public static void main(String[] args) throws Exception {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        String path = System.getProperty("user.dir");
        System.out.println(path);
        driver.get(path + "/src/test/java/Selenium/test.html");
        String head = driver.findElement(By.xpath("//body/h1")).getText();
        System.out.println(head);
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Good Night");
        //driver.findElement(By.id("Male")).click();
        List<WebElement> elements = driver.findElements(By.name("sex"));
        String gender = "male";
        for (WebElement e : elements) {
            String value = e.getAttribute("id");

            if (value.equalsIgnoreCase(gender)) {
                e.click();
                System.out.println(gender + " button clicked");
                break;


            }
        }

        driver.findElement(By.name("alert")).click();
        driver.switchTo().alert().accept();
        driver.findElement(By.name("confirm")).click();
        driver.switchTo().alert().dismiss();
        driver.findElement(By.name("prompt")).click();
        driver.switchTo().alert().sendKeys("good evening");
        driver.switchTo().alert().accept();
        driver.switchTo().alert().accept();
    }
}
