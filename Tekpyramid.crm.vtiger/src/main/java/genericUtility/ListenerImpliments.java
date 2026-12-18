   package genericUtility;

import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenerImpliments implements ITestListener, ISuiteListener {
	public  ExtentReports reports;
	public static ExtentTest test;
	String ss;

	public void onStart(ISuite s) {
		JavaUtility ju = new JavaUtility();
		String datetime = ju.calender("dd-mm-yy hh-mm-ss");
		ExtentSparkReporter es = new ExtentSparkReporter(".//ExtentReports//Reports" + datetime + ".html");
		es.config().setDocumentTitle("ExtentReports");
		es.config().setTheme(Theme.DARK);
		es.config().setTimeStampFormat(datetime);
		es.config().setReportName("Vtiger Report");
		System.out.println("On Start Suite");
		reports = new ExtentReports();
		reports.attachReporter(es);
		reports.setSystemInfo("Base Os", "windows");
		reports.setSystemInfo("Base Browser", "Chrome");
		reports.setSystemInfo("Test engineer", "satya narayan dash");

	}

	public void onFinish(ISuite s) {
		System.out.println("On Finish Suite");
		reports.flush();
		
	}

	public void onTestStart(ITestResult result) {
		String methodname = result.getMethod().toString();
		test = reports.createTest(methodname);
		System.out.println("on Test Start");
	}

	public void onStart(ITestResult result) {
		System.out.println("On start Test");
	}

	public void onFinish(ITestResult result) {
		System.out.println("On start Finsish");
	}

	public void onTestSuccess(ITestResult result) {
		String methodname = result.getMethod().toString();
	    test=test.log(Status.PASS, methodname + " Executed successfully");
		System.out.println("On test successful");
	}

	public void onTestFailure(ITestResult result) {
		String methodname = result.getMethod().toString();

	test=test.log(Status.FAIL, methodname + " Failed");
	test=test.fail(result.getThrowable());
		WebDriverUtility wdu = new WebDriverUtility();
		WebDriver driver = BaseClass.sdriver;
		try {
			ss = wdu.takeScreenshotOfWebpage(driver);
		} catch (Exception e) {
			e.printStackTrace();
		}
		test=test.addScreenCaptureFromBase64String(ss, methodname);
	}

	public void onTestSkipped(ITestResult result) {
		String methodname = result.getMethod().toString();

		test=test.log(Status.SKIP, methodname + " Test Skipped");
		System.out.println("On Test Skipped");
	}
}
