package SeleniumSelect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class Example1 {

    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        /*
        <select></select> tage to be present then we use the slect keyword
         */
        WebElement sele=driver.findElement(By.xpath("//select[@id='dropdown-class-example']"));
        Select se=new Select(sele);
        //se.selectByIndex(1);
        se.selectByValue("option1");
        //se.selectByVisibleText("Option3");

        /*
        with for loop fetch the values
         */

   /*
        List<WebElement> io=driver.findElements(By.xpath("//select[@id='dropdown-class-example']/option"));
        String vals="Option3";
        for(int i=0;i<=io.size()-1;i++){

          //  System.out.println(io.get(i).getText());

            if(vals.equals(io.get(i).getText())){
                io.get(i).click();
                System.out.println("The value is present in dropdown");
                break;
            }

*/

     List<WebElement> options= se.getOptions();

      options.get(10).click();





        }








    }

