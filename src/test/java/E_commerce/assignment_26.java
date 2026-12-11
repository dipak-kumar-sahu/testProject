package DipakKumar;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class assignment_26 {
    static boolean clickElement(WebElement element){
        Boolean enabled;
        if (element.isEnabled()){
            element.click();
            enabled=true;
        }
        else {

            System.out.println("Element is Disabled ");
            enabled=false;
        }
        return enabled;

    }

    public static void main(String[] args) {
        ChromeDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        String path=System.getProperty("user.dir");
        System.out.println(path);
        driver.get(path+"\\src\\main\\java\\TheQAGuy007\\AssignmentFiles\\inputs.html");

        //radiobuttons

        WebElement element1=driver.findElement(By.xpath("//input[@value='male']"));
        WebElement element2=driver.findElement(By.xpath("//input[@value='female']"));
        WebElement element3=driver.findElement(By.xpath("//input[@value='other']"));

        if(clickElement(element1))element1.click();
        if(clickElement(element2))element2.click();
        if(clickElement(element3))element3.click();

        //checkbox

        WebElement element4=driver.findElement(By.xpath("//input[@id='subscribe']"));
        WebElement element5=driver.findElement(By.xpath("//input[@id='terms']"));
        WebElement element6=driver.findElement(By.xpath("//input[@id='offers']"));

        if (clickElement(element4))element4.click();
        if (clickElement(element5))element5.click();
        if (clickElement(element6))element6.click();

        //input
        WebElement element7= driver.findElement(By.cssSelector("input#username"));
        WebElement element8= driver.findElement(By.xpath("//input[@id='email']"));
        WebElement element9= driver.findElement(By.cssSelector("input#password"));
        WebElement element10= driver.findElement(By.cssSelector("input#disabledField"));

        if (clickElement(element7))element7.sendKeys("dipak kumar");
        if (clickElement(element8))element8.sendKeys("kumar@gmail.com");
        if (clickElement(element9))element9.sendKeys("123456");
        if (clickElement(element10))element10.sendKeys("disabled field");

        //dropdown
        WebElement element11=driver.findElement(By.cssSelector("select#country"));
        Select dropdown=new Select(element11);
        if (clickElement(element11)){
            dropdown.selectByVisibleText("USA");
            dropdown.selectByValue("canada");
        }


        //multiple select
        Select element12=new Select(driver.findElement(By.cssSelector("select#skills")));
        element12.selectByValue("java");
        element12.selectByIndex(1);
        element12.selectByVisibleText("Python");




    }

}
