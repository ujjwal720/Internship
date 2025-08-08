package SeleniumWaits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Explicitwaitinvisibilty {

    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
        WebElement start=driver.findElement(By.xpath("//div[@id='start']/button"));
        start.click();
        WebElement ele=driver.findElement(By.xpath("//div[@id='loading']"));
        WebDriverWait waits=new WebDriverWait(driver, Duration.ofSeconds(10));
        waits.until(ExpectedConditions.invisibilityOf(ele));
        WebElement writtemword=driver.findElement(By.xpath("//div[@id='finish']/h4"));
        String klm=writtemword.getText();
        System.out.println(klm);
        driver.quit();






    }
}
