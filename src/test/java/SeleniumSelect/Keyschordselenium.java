package SeleniumSelect;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keyschordselenium {

    public static void main(String[] args) {


        /*
        Keyboard events
         */
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com/");
      WebElement op= driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        String io= Keys.chord(Keys.SHIFT,"ICC Champions trophy");
        op.sendKeys(io);






    }
}
