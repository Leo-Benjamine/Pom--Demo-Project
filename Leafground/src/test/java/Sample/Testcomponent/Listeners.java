package Sample.Testcomponent;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import External.report.Testreport;

public class Listeners extends Basetest implements ITestListener {
	Testreport report = new Testreport();
	
	@Override
    public void onTestStart(ITestResult result) {
        System.out.println("🟡 Test Started: " + result.getName());
        report.startTest(result.getName());
    }
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("✅ Test Passed: " + result.getName());
        report.logSuccess(result.getName());
    }
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("❌ Test Failed: " + result.getName());
        String path = getscreenshort(result.getName(), driver);
		report.logFailure(result.getName(), path);
    }
    @Override
    public void onFinish(ITestContext context) {
        System.out.println("📘 Test Suite Finished");
        report.flushReport();
    }
}
