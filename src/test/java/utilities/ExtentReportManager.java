package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener {

	public ExtentSparkReporter sparkreporter;
	public ExtentReports extent;
	public ExtentTest test;
	public String repName;

	@Override
	public void onStart(ITestContext testcontext) {

		/*
		 * SimpleDateFormat df=new SimpleDateFormat("yyy.MM.dd.mm.ss"); Date dt=new
		 * Date(); String currentTime = df.format(dt);
		 */

		String timeStamp = new SimpleDateFormat("yyy.MM.dd.HH.mm.ss").format(new Date());
		repName = "Test-Report" + timeStamp + ".html";
		sparkreporter = new ExtentSparkReporter("./Reports/" + repName);
		sparkreporter.config().setDocumentTitle("Final framewofk Report");
		sparkreporter.config().setReportName("Functional testing");
		sparkreporter.config().setTheme(Theme.DARK);
		extent = new ExtentReports();
		extent.attachReporter(sparkreporter);
		extent.setSystemInfo("Application", "opencart");
		extent.setSystemInfo("Module", "admin");
		extent.setSystemInfo("Sub Module", "Customer");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
		extent.setSystemInfo("Environment", "QA");

		String os = testcontext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("operating System", os);

		String browser = testcontext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("browser", browser);

		List<String> includegroups = testcontext.getCurrentXmlTest().getIncludedGroups();
		if (!includegroups.isEmpty()) {
			extent.setSystemInfo("Groups", includegroups.toString());

		}

	}

	@Override
	public void onTestSuccess(ITestResult result) {

		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());// to display groups in report
		test.log(Status.PASS, result.getName() + "got successfully executed");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());// to display groups in report
		test.log(Status.FAIL, result.getName() + "got failed");
		test.log(Status.INFO, result.getThrowable().getMessage());
		try {
			String imagepath = new BaseClass().captureScreenshot(result.getName());
			test.addScreenCaptureFromPath(imagepath);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, result.getName() + "got skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());

	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
		String extentfile = "./Reports/" + repName;
		File ffile = new File(extentfile);
		try {
			Desktop.getDesktop().browse(ffile.toURI());
		} catch (IOException e) {

			e.printStackTrace();
		}

	}

}
