package base;

	
	
	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.ExtentTest;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
	import io.restassured.RestAssured;
	import org.testng.annotations.*;

	public class BaseTest {
	    protected static String BASE_URL = "https://thinking-tester-contact-list.herokuapp.com/users";
	    protected static String token;
	    protected static String contactId;

	    protected static ExtentReports extent;
	    protected static ExtentTest test;

	    @BeforeSuite
	    public void setupReport() {
	        ExtentSparkReporter reporter = new ExtentSparkReporter("target/ExtentReport.html");
	        extent = new ExtentReports();
	        extent.attachReporter(reporter);
	    }

	    @BeforeClass
	    public void setupRestAssured() {
	        RestAssured.baseURI = BASE_URL;
	    }

	    @AfterSuite
	    public void tearDownReport() {
	        extent.flush();
	    }
	}

