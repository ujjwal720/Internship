package DynamicElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Example1 {

    public static void main(String[] args) throws InterruptedException {

        /*
        Dynamic Webelemnt in selenium using the contains in the xpath
        in the xpath
         */


        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       //driver.findElement(By.xpath("//input[@name='name80ef8e03']")).sendKeys("hello");
       //driver.findElement(By.xpath("(//input[contains(@name,'name')])[1]")).sendKeys("Varun");
        driver.findElement(By.xpath("(//input[starts-with(@name,'name')])[1]")).sendKeys("Varun");
        Thread.sleep(3000);
        driver.quit();








    }
}
