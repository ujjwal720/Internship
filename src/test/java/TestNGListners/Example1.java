package TestNGListners;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestNGListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


@Listeners(TestNGListners.Example2.class)
public class Example1 {

    @Test
    public void test1() throws InterruptedException {
        SoftAssert ass=new SoftAssert();
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com/");
        ass.assertEquals("Google","Google");
        Thread.sleep(2000);
        ass.assertAll();
        driver.quit();
    }
}
