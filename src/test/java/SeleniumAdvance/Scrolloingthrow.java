package SeleniumAdvance;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrolloingthrow {

    /*
    When to us eexecutor-:
     */

    public static void main(String[] args) {


        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        WebElement io=driver.findElement(By.xpath("//button[@id='mousehover']"));
        JavascriptExecutor ui=(JavascriptExecutor)driver;
        ui.executeScript("arguments[0].scrollIntoView();",io);


    }
}
