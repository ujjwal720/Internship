package BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

public class BasePage
{
    public  WebDriver web;

    @BeforeMethod
    public void start(){
        web = new ChromeDriver();
        web.manage().window().maximize();
        web.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        web.get("https://letcode.in/test");

    }

    //    @AfterMethod
    public void quit(){
        if (web != null) {
            web.quit();
        }
    }
    public void sleep() throws InterruptedException {
        Thread.sleep(1500);
    }
//    public void isClickable(WebElement element){
//        WebDriverWait wait = new WebDriverWait(web,Duration.ofSeconds(5));
//        wait.until(ExpectedConditions.elementToBeClickable(element));
//    }
}
