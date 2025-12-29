package utilities;

import org.testng.ITestListener;

import java.awt.Desktop;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener {
	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	String repName;

	public void onStart(ITestContext context) {
//		SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.ss");
//		Date date = new Date();
//		String formatedDate=df.format(date);
//		below code is simplefied code of abouve three line"
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.ss").format(new Date());
		repName = "Test-Report" + timeStamp + ".html";
		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/extentReports/"+repName);
		sparkReporter.config().setDocumentTitle("AutomationReport");
		sparkReporter.config().setReportName("Functional Testing");
		sparkReporter.config().setTheme(Theme.DARK);

		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Computer Name", "Feista");
		extent.setSystemInfo("Browser", "Chrome");
		extent.setSystemInfo("ENV", "QA");
		extent.setSystemInfo("Tester", System.getProperty("user.name"));
		
		
		String os = context.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("OS", os);
		
		String browser = context.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);
		
		List<String> includedGroups = context.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty()) {
			extent.setSystemInfo("Groups", includedGroups.toString()); 
		}
		
		
	}

	public void onTestSuccess(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS, "Test Case passed is " + result.getName());
	}

	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL, "Test Case Failed is " + result.getName());
		test.log(Status.INFO, "Test Fail log " + result.getThrowable());
		
//		Take screen shot 
		try {
			String impPath = new BaseClass().ScreenShot(result.getName());
			test.addScreenCaptureFromPath(impPath);
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, "Test Case Skipped is " + result.getName());
		test.log(Status.INFO, "Test Skipped log " + result.getThrowable());
	}

	public void onFinish(ITestContext context) {
		extent.flush();
//		Open report after the test completion
		 String extentReportPath = System.getProperty("user.dir")+"\\extentReports\\"+repName;
 File extentReport = new File(extentReportPath);
		 try {
			 Desktop.getDesktop().browse(extentReport.toURI());
		 }catch (Exception e) {
			e.printStackTrace();
		}
	}
}
