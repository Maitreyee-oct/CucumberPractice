package com.vtiger.pages;

import com.vtiger.utilities.CommonMethods;
import com.vtiger.utilities.ExtentReportManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends CommonMethods {

    //private WebDriver driver;

    /*public void validlogin(){
        driver.findElement(By.xpath("//input[@name='user_name']")).clear();
        driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys("admin");
        driver.findElement(By.xpath("//input[@name='user_password']")).clear();
        driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys("admin");
        driver.findElement(By.xpath("//input[@name='user_name']")).click();
    }

    public void invalidlogin(){
        driver.findElement(By.xpath("//input[@name='user_name']")).clear();
        driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys("admin123");
        driver.findElement(By.xpath("//input[@name='user_password']")).clear();
        driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys("admin");
        driver.findElement(By.xpath("//input[@name='user_name']")).click();
    }*/

    /*public void login(String userid, String pwd){
        driver.findElement(By.xpath("//input[@name='user_name']")).clear();
        driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(userid);
        driver.findElement(By.xpath("//input[@name='user_password']")).clear();
        driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys(pwd);
        driver.findElement(By.xpath("//input[@name='user_name']")).click();
    }

    public boolean logoExist(){
        return driver.findElement(By.xpath("//img[@src='include/images/vtiger-crm.gif']")).isDisplayed();
    }

    public boolean keyModuleExist(){
        return driver.findElement(By.xpath("//font[text(),'Key Modules']")).isDisplayed();
    }

    public boolean usernameTextboxExist(){
        return driver.findElement(By.xpath("//input[@name='user_name']")).isDisplayed();
    }*/

    private WebDriver driver;

    public LoginPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath="//input[@name='user_name']")
    public WebElement tb_username;

    @FindBy(name = "user_password")
    public WebElement tb_password;

    @FindBy(name = "Login")
    public WebElement btn_login;

    @FindBy(xpath = "//*[contains(text(),'123You must specify a valid username and password.')]")
    public WebElement error_msg;

    @FindBy(xpath = "//img[@src='include/images/vtiger-crm.gif']")
    public WebElement img_logo;

    @FindBy(xpath = "//font[text(),'Key Modules']")
    public WebElement lbl_keyModule;

    public void login(String userid, String pwd)
    {
        try {
            /*tb_username.clear();
            tb_username.sendKeys(userid);
            tb_password.clear();
            tb_password.sendKeys(pwd);
            btn_login.click();*/

            setUsername(userid);
            setPassword(pwd);

            clickLogin();
            ExtentReportManager.logPass("user id="+ userid +" and password="+pwd+" has been entered and login button clicked" + "<a href = "+takeScreenshot() + "><span class='label start-time'>Screenshot</span></a>");
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public void setUsername(String userid)
    {
        //tb_username.clear();
        //tb_username.sendKeys(userid);

        type(tb_username,userid);
    }

    public void setPassword(String pwd)
    {
        //tb_password.clear();
        //tb_password.sendKeys(pwd);

        type(tb_password,pwd);
    }

    public void clickLogin()
    {
        //btn_login.click();

        clickElement(btn_login);
    }

    public void logoExist()
    {
        //return img_logo.isDisplayed();
        elementExist(img_logo);
        ExtentReportManager.logPass("Logo displayed successfully on Login Page" + "<a href = "+takeScreenshot() + "><span class='label start-time'>Screenshot</span></a>");
    }

    public void keyModuleExist()
    {
        //return lbl_keyModule.isDisplayed();
        elementExist(lbl_keyModule);
        ExtentReportManager.logPass("Key Module displayed successfully on Login Page");
    }

    public void usernameTextBoxExist()
    {
        //return tb_username.isDisplayed();
        elementExist(tb_username);
        ExtentReportManager.logPass("Username textbox displayed successfully on Login Page" + "<a href = "+takeScreenshot() + "><span class='label start-time'>Screenshot</span></a>");
    }

    public void errorMsgExist() {
        //return error_msg.isDisplayed();
        elementExist(error_msg);
        ExtentReportManager.logPass("Error Message displayed successfully on Login Page");
    }


}
