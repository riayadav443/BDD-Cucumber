package Screens;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class eComDashboardPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "(//input[@name='search'])[2]")
    WebElement searchInputBox;

    @FindBy(xpath = "(//button[@class='btn btn-custom'])[3]")
    WebElement cartBtn;

    By AddToCart = By.xpath("//*[text()=' Add To Cart']");


    public eComDashboardPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
        // Setting the implicit wait for 10 seconds
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

    public void enterSearch(String Item) {
        wait.until(ExpectedConditions.visibilityOf(searchInputBox));
        searchInputBox.sendKeys(Item);
        searchInputBox.sendKeys(Keys.ENTER);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public void clickAddToCartBtn() {
        driver.findElement(AddToCart).click();
    }

    public void clickCartBtn(){

        wait.until(ExpectedConditions.elementToBeClickable(cartBtn));
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        cartBtn.click();
    }

    public boolean isItemAddedToCart(String Item) {

        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='" + Item + "']"))
       );
        System.out.println(element.getText());
        if (element.isDisplayed()){
            return true;
        }else {
            return  false;
        }

    }

}
