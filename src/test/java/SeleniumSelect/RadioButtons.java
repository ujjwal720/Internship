package SeleniumSelect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class RadioButtons {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        List<WebElement> radio=driver.findElements(By.xpath("//input[@class='radioButton']"));

        for(int i=0;i<=radio.size()-1;i++){

       String s=     radio.get(i).getDomAttribute("value");

       if(s.equals("radio3")){

           radio.get(i).click();
           Thread.sleep(3000);
       }


        }

        driver.quit();





    }
}
