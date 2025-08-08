package DataProviders;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Practice1 {


    @Test(dataProvider="testdata")
    public void test1(String username,String pass) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/client");
        driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys(username);
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='userPassword']")).sendKeys(pass);
        Thread.sleep(1000);
        driver.quit();
    }


    @DataProvider
    public Object[][] testdata(){

        Object[][] io=new Object[2][2];

        io[0][0]="name@yopmail.com";
        io[0][1]="Admin@123";
        io[1][0]="name2@yopmail.com";
        io[1][1]="Ad,in@123";

        return io;


    }
}
