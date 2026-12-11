package DipakKumar;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class assignment_22 {
    public static void main(String[] args) {
        ChromeDriver driver=new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        WebElement search= driver.findElement(By.xpath("//input[@role='searchbox']"));
        search.sendKeys("iphone 16");
        driver.findElement(By.id("nav-search-submit-button")).click();
        List<WebElement> elements=driver.findElements(By.xpath("//button[@aria-label='Add to cart']"));
        int count= elements.size();
        System.out.println("No of search results are :"+count);



        driver.close();

    }

}
