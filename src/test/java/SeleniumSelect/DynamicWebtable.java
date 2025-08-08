package SeleniumSelect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.SQLOutput;
import java.util.List;

public class DynamicWebtable {
    public static void main(String[] args) throws InterruptedException {

        /*
        Dynamic web table which is npt consisted values keep on chnaging
         */
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/test/web-table-element.php");
        List<WebElement> rows=driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr/td[1]"));
        List<WebElement> cols=driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr[1]/td"));
        System.out.println(rows.size());
        System.out.println(cols.size());
        String company="IDFC Bank";
       /*
        for(int i=0;i<= rows.size()-1;i++){

            System.out.println(rows.get(i).getText());
        }


        */
        int flag=0;
        int count=0;
        for(int i=0;i<=rows.size()-1;i++){

            count++;
            List<WebElement> data=driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr[" + count + "]/td"));
            String company1=rows.get(i).getText();
            if (company1.equals("IDFC Bank")) {

                for (int j = 0; j <= cols.size() - 1; j++) {
                    flag=1;
                    System.out.println(data.get(j).getText());

                }

                if(flag==1){

                    break;
                }

            }


        }













    }
}
