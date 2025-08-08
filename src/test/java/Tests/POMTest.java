package Tests;

import BasePage.BasePage;
import POM.Pages;
import org.testng.annotations.Test;

import java.time.Duration;

public class POMTest extends BasePage {


    @Test
    public void AddProduct() throws InterruptedException {
        Pages.POMPage add = new Pages.POMPage(web);
        web.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        add.ClickPom();
        add.AddAllProduct();
        add.OpenCart();

        add.CheckoutBtn();
        add.ContinueShopping();
    }
}
