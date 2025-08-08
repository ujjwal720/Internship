package SeleniumWaits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitWait {

    public static void main(String[] args) {


        /*
        Explicit wait ---
         */
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://practicesoftwaretesting.com/");
        WebDriverWait waits=new WebDriverWait(driver, Duration.ofSeconds(1));
        WebElement contactus=driver.findElement(By.xpath("//a[text()='Contact']"));
        waits.until(ExpectedConditions.elementToBeClickable(contactus));
        contactus.click();




    }
}
