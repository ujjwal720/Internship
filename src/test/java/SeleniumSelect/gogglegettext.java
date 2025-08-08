package SeleniumSelect;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class gogglegettext {
    public static void main(String[] args) throws InterruptedException {


        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.co.in/");
        driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys("Hello");
        WebElement area1= driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        Thread.sleep(2000);
        System.out.println(area1.getText());
       // JavascriptExecutor js = (JavascriptExecutor) driver;
      //  String textValue = (String) js.executeScript("return arguments[0].value;", area1);


    }
}
