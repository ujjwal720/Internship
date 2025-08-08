package SeleniumAdvance;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class google {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.co.in/");
        driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys("Rohit Sharma");
        WebElement area1= driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String textValue = (String) js.executeScript("return arguments[0].value;", area1);
        System.out.println(textValue);



    }
}
