import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listenerimp implements ITestListener,ISuiteListener{
	public void onStart(ISuite s) {
		System.out.println("Listener:suite started");
	}
public void onFinish(ISuite s) {
	System.out.println("Listener:suite Finish");
}
public void onStart(ITestContext context) {
	System.out.println("Listener:Test Start");
}
public void onTestStart(ITestContext ic) {
	System.out.println("Listener:Test Started");
}
public void onTestSuccess(ITestResult ir) {
	System.out.println("Listener:Test success");
}
public void onTestFailure(ITestResult result) {
	System.out.println("Listener:Test failed");
}
public void onTestSkipped(ITestResult result) {
	System.out.println("Listener:Test Skipped");
}
public void onFinish(ITestContext context) {
	System.out.println("Listener:Test Finished");
}
}
