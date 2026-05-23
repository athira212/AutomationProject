package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page.Cart;
import page.CheckOut;
import page.Collections;
import page.Home;
import page.ShopAllProducts;

public class KhameeBase {

	public static WebDriver driver;
	public static ExtentSparkReporter reporter;
	public static ExtentReports extent;
	public static ExtentTest test;

	public Home home;
	public Collections collections;
	public ShopAllProducts products;
	public Cart cart;
	public CheckOut checkout;

	@BeforeTest
	public void setup() {

		reporter = new ExtentSparkReporter("./Reports/myreport.html");
		reporter.config().setDocumentTitle("AutomationReport");
		reporter.config().setReportName("Functional Test");
		reporter.config().setTheme(Theme.DARK);
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname", "localhost");
		extent.setSystemInfo("os", "windows10");
		extent.setSystemInfo("testername", "abc");
		extent.setSystemInfo("Browser Name", "chrome");
		driver = new ChromeDriver();
		driver.get("https://khaamee.com/");
		driver.manage().window().maximize();
	}

	@BeforeMethod
	public void mthd() {
		home = new Home(driver);
		collections = new Collections(driver);
		products = new ShopAllProducts(driver);
		cart = new Cart(driver);
		checkout = new CheckOut(driver);

	}

	@AfterMethod
	public void aftrmthd(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			test.log(Status.FAIL, "test case failed is " + result.getName());
			test.log(Status.FAIL, "test case failed is " + result.getThrowable());
		}

		else if (result.getStatus() == ITestResult.SKIP) {
			test.log(Status.SKIP, "test case skipped is " + result.getName());
		}

		else if (result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, "test case passed is " + result.getName());
		}
	}

	@AfterTest
	public void terdown() {
		extent.flush();//to save the test execution report
		driver.quit();//Closes all browser windows
	}
}
