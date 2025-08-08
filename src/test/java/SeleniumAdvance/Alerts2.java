package SeleniumAdvance;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts2 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.automationtesting.in/Alerts.html");
        driver.findElement(By.xpath("//ul[@class='nav nav-tabs nav-stacked']/li[2]/a")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
        Thread.sleep(1000);
        driver.switchTo().alert().accept();
        String yu=driver.findElement(By.xpath("//p[@id='demo']")).getText();
        System.out.println(yu);
        driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
        Thread.sleep(1000);
        driver.switchTo().alert().dismiss();
        String yuz=driver.findElement(By.xpath("//p[@id='demo']")).getText();
        System.out.println(yuz);





    }
}
