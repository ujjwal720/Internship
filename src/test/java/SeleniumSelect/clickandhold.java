package SeleniumSelect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class clickandhold {
    public static void main(String[] args) throws InterruptedException {


        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://raw.githack.com/IITC-CE/jquery-taphold/master/demo.html");
        WebElement ele=driver.findElement(By.xpath("//div[@id='1']"));
        Actions io=new Actions(driver);
        io.clickAndHold(ele).pause(Duration.ofSeconds(3)).release().perform();
        ele.click();


    }
}
