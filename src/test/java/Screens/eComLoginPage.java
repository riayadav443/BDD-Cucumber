package Screens;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class eComLoginPage {

    WebDriver driver;

    @FindBy(xpath = "//input[@id='userEmail']")
    private WebElement email;

    @FindBy(xpath = "//input[@id='userPassword']")
   private WebElement password;

    @FindBy(xpath = "//input[@id='login']")
   private WebElement loginBtn;

    public eComLoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);

    }

    public void enterEmail(String Email){
        email.sendKeys(Email);

    }
    public void enterPassword(String pwd){
        password.sendKeys(pwd);
    }

    public void clickLogin(){
        loginBtn.click();
    }
}
