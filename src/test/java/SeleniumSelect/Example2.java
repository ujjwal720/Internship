package SeleniumSelect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Example2 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        WebElement op=driver.findElement(By.xpath("//input[@id='autocomplete']"));
        op.sendKeys("aus");
        WebDriverWait io=new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement ul=driver.findElement(By.xpath("//ul[@id='ui-id-1']"));
        io.until(ExpectedConditions.elementToBeClickable(ul));
        List<WebElement> lists=driver.findElements(By.xpath("//ul[@id='ui-id-1']/li"));
        for(int i=0;i<=lists.size()-1;i++){
            System.out.println(lists.get(i).getText());

        }




    }
}
