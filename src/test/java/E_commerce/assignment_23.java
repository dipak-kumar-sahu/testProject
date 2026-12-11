package E_commerce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class assignment_23 {
    public static void main(String[] args) throws Exception {
        ChromeDriver driver=new ChromeDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.findElement(By.xpath("//input[@data-test='search-query']")).sendKeys("Pliers");
        driver.findElement(By.xpath("//button[@data-test='search-submit']")).click();

        Thread.sleep(5000);
        List<WebElement> elementName=driver.findElements(By.xpath("//h5[@data-test='product-name']"));
        List<String> name=new ArrayList<>();
        for(WebElement n:elementName){
            name.add(n.getText());

        }

        List<WebElement> elementPrice=driver.findElements(By.xpath("//span[@data-test='product-price']"));
        List<String>price=new ArrayList<>();
        for (WebElement P:elementPrice){
            price.add(P.getText());
        }

        for (int i=0;i< name.size();i++){
            System.out.println(name.get(i) + ":" + price.get(i));
        }

        driver.close();
    }
}
