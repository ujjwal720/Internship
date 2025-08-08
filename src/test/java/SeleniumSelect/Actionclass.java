package SeleniumSelect;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actionclass {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
       driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        WebElement l= driver.findElement(By.xpath("//button[@id='mousehover']"));
        JavascriptExecutor op=(JavascriptExecutor)driver;
        op.executeScript("arguments[0].scrollIntoView(true);", l);
        Actions o=new Actions(driver);
        o.moveToElement(l).build().perform();
        Thread.sleep(3000);





    }
}
