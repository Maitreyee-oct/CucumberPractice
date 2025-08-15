package com.vtiger.steps;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.codoid.products.exception.FilloException;
import com.vtiger.pages.HomePage;
import com.vtiger.pages.LoginPage;
import com.vtiger.utilities.ExtentReportManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.Map;


public class LoginSteps extends BaseSteps {

    private static ExtentReports extent;
    private static ExtentTest test;

    @Before
    public void getScenarioName(Scenario scenario)
    {
        ExtentReportManager.getInstance();
        ScenarioName = scenario.getName();
        ExtentReportManager.startTest(ScenarioName);
        if (extent == null) {
            ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter("target/extent-reports/extent-report.html");
            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);
        }
        test = extent.createTest(scenario.getName());
    }

    @After
    public void tierDown()
    {
        ExtentReportManager.endTest();
        closeApp();
    }

    @Given("user should be on login page")
    public void user_should_be_on_login_page() throws FilloException {
        initiation();
    }

    @When("user enters the valid credentials")
    public void user_enters_the_valid_credentials() {
        //driver.findElement(By.name("user_name")).sendKeys("admin");
        //driver.findElement(By.name("user_password")).sendKeys("admin");

        //lp.setUsername("admin");
        //lp.setPassword("admin");

        lp.setUsername(dt.get(ScenarioName).get("Userid"));
        lp.setPassword(dt.get(ScenarioName).get("Password"));
    }

    @When("user enters the invalid credentials")
    public void user_enters_the_invalid_credentials() {
        //driver.findElement(By.name("user_name")).sendKeys("admin");
        //driver.findElement(By.name("user_password")).sendKeys("admin123");

        //lp.setUsername("admin123");
        //lp.setPassword("admin");

        lp.setUsername(dt.get(ScenarioName).get("Userid"));
        lp.setPassword(dt.get(ScenarioName).get("Password"));
    }

    @When("click on login button")
    public void click_on_login_button() {
        //driver.findElement(By.name("Login")).click();
        lp.clickLogin();
        ExtentReportManager.logInfo("Entered valid credentials and clicked login");
    }

    @Then("user should be navigated to home page")
    public void user_should_be_navigated_to_home_page() {
        driver.findElement(By.linkText("Home")).isDisplayed();
        hp.linkHomeExist();
    }

    @Then("user can see the logout link")
    public void user_can_see_the_logout_link() {
        driver.findElement(By.linkText("Logout")).isDisplayed();
        hp.linkLogoutExist();
    }

    @Then("user should be navigated to login page")
    public void user_should_be_navigated_to_login_page() {
        //driver.findElement(By.name("user_name")).isDisplayed();
        lp.usernameTextBoxExist();
    }
    @Then("user can see the error message")
    public void user_can_see_the_error_message() {
        //driver.findElement(By.xpath("//*[contains(text(),'You must specify a valid username and password.')]")).isDisplayed();
        lp.errorMsgExist();
    }

    @When("user enters the invalid credentials as username {string} and password {string}")
    public void user_enters_the_invalid_credentials_as_username_and_password(String uid, String pwd) {
        lp.setUsername(uid);
        lp.setPassword(pwd);
    }

    @When("user enters the invalid credentials {string}, {string} and click on login button")
    public void user_enters_the_invalid_credentials_and_click_on_login_button(String uid, String pwd, io.cucumber.datatable.DataTable dataTable) {
        List <Map<String, String>> lst = dataTable.asMaps();
        for(Map<String, String> map : lst){
            lp.setUsername(map.get("uid"));
            lp.setPassword(map.get("pwd"));
            lp.clickLogin();
        }
    }

}
