package External.report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Testreport {
	static ExtentReports extent;
    ExtentTest test;
	public static ExtentReports getReportObject() {
	String	path= System.getProperty("user.div")+"//report//index.html";
	ExtentSparkReporter extentreport = new ExtentSparkReporter(path);
	extentreport.config().setReportName("Demo");
	extentreport.config().setDocumentTitle("Automation Testing result");
	
	ExtentReports extents = new ExtentReports();
	extents.attachReporter(extentreport);
	extents.setSystemInfo("Tester", "Leo Benjamine");
	
	return extents;

	}
	public static ExtentReports config() {
		// TODO Auto-generated method stub
		return null;
	}
	public ExtentTest startTest(String testName) {
        test = extent.createTest(testName);
        return test;
    }

    // ✅ Log success message
    public void logSuccess(String testName) {
        test.log(Status.PASS, "✅ " + testName + " passed successfully");
    }

    // ✅ Log failure with screenshot
    public void logFailure(String testName, String screenshotPath) {
        test.log(Status.FAIL, "❌ " + testName + " failed");
        try {
            test.addScreenCaptureFromPath(screenshotPath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Flush the report
    public void flushReport() {
        extent.flush();
    }
	

}
