package TestNGListners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class Example2 implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {

        System.out.println(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        System.out.println("Test is success ");

    }

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println("Test is failed");

    }

    @Override
    public void onTestSkipped(ITestResult result) {

    }

    @Override
    public void onStart(ITestContext context) {

        System.out.println("Test is intilaized");

    }

    @Override
    public void onFinish(ITestContext context) {

        System.out.println("At last test is finished");

    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {

    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

    }
}
