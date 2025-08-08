package POM;

import BasePage.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pages extends BasePage {


    public static class POMPage extends BasePage
    {
        public WebDriver web;
        public POMPage(WebDriver web){
            this.web = web;
            PageFactory.initElements(web,this);
        }


        @FindBy(linkText = "Page Object Model") WebElement Pom;
        public void ClickPom() {Pom.click();}

        @FindBy(xpath = "//span[contains(text(),'Add to Cart')]") WebElement AddCart;
        public void AddToCart(){

            ((JavascriptExecutor) web).executeScript("window.scrollBy(0, 200);");
            AddCart.click();}

        @FindBy(xpath = "//span[contains(text(),'Products')]") WebElement Products;
        public void BackToProducts(){Products.click();}

        @FindBy(xpath = "//section/div/div[2]/div[3]") WebElement TShirt;
        public void OpenTShirt(){TShirt.click();}

        @FindBy(xpath = "//section/div/div[2]/div[4]") WebElement Purse;
        public void OpenPurse(){Purse.click();}

        @FindBy(xpath = "//button[@class='button is-pulled-right'][1]") WebElement Cart;
        public void OpenCart(){Cart.click();}

        @FindBy(xpath = "//button[contains(text() , 'Checkout')]") WebElement Checkout;
        public void CheckoutBtn(){
            Actions actions = new Actions(web);
            actions.moveToElement(Checkout);
            Checkout.click();
            web.switchTo().alert().accept();
        }

        @FindBy(xpath = "//button[contains(text(),'Continue Shopping')]") WebElement Continue;
        public void ContinueShopping(){Continue.click();}

        public void AddAllProduct(){
            for (int i = 1; i <= 15 ; i++) {
                WebElement name =web.findElement(By.xpath("//section/div/div[2]/div["+i+"]"));
                name.click();
                AddToCart();
                BackToProducts();
            }
        }
    }


}
