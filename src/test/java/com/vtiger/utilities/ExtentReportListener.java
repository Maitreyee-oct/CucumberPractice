package com.vtiger.utilities;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.vtiger.steps.BaseSteps;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;

public class ExtentReportListener implements ITestListener{

        public ExtentReports extent;
        public ExtentTest test;


        @Override
        public void onStart(ITestContext context) {
            ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter("target/extent-reports/extent-report.html");
            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);
        }

        @Override
        public void onTestStart(ITestResult result) {
            String testName = result.getMethod().getMethodName();
            test = extent.createTest(testName);
            //test = extent.createTest(BaseSteps.ScenarioName);
        }

        @Override
        public void onTestSuccess(ITestResult result) {
            test.pass("Test passed");
        }

        @Override
        public void onTestFailure(ITestResult result) {
            test.fail(result.getThrowable());
        }

        @Override
        public void onTestSkipped(ITestResult result) {
            test.skip("Test skipped");
        }

        @Override
        public void onFinish(ITestContext context) {
            extent.flush(); //finalize the report
        }


}
