package SeleniumWaits;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;
import java.util.function.Function;

public class Fluentwait {

    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Wait<WebDriver> fluent=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);

      WebElement contacts =fluent.until(new Function<WebDriver, WebElement>() {
          @Override
          public WebElement apply(WebDriver driver) {
              WebElement ele= driver.findElement(By.xpath("//a[text()='Contact']"));
              if(ele.isDisplayed()){

                  return ele;
              }

              else{

                  return null;
              }
          }
      });

      contacts.click();












    }
}
