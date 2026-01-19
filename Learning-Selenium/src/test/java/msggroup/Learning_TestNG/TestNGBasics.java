package msggroup.Learning_TestNG;

import org.testng.annotations.*;

public class TestNGBasics {

	//===================== Precondition annotations ======================//

	// The @BeforeSuite annotated method will run before the execution
	// of all test methods in the suite.
	@BeforeSuite
	public void setUp() {
		System.out.println("Set Up System properties for Browser");
	}
	
	// The @BeforeTest annotated method will be executed before the execution
	// of all test methods of available classes belonging to that folder.
	@BeforeTest
	public void launchBrowser() {
		System.out.println("Launch the browser");
	}
	
	// The @BeforeClass annotated method will be executed before the first
	// method of the current class is invoked.
	@BeforeClass
	public void openWebPage() {
		System.out.println("Open a web page");
	}
	
	// The @BeforeMethod annotated method will be executed before each test
	// method will run.
	@BeforeMethod
	public void login() {
		System.out.println("Login to app");
	}


	//=============================== Tests ===============================//

	// The method written after the @Test annotation is considered as a test case.
	@Test
	public void checkPageTitle() {
		System.out.println("Check Page Title");
	}

	@Test
	public void performSearch() {
		System.out.println("Perform search");
	}

	@Test
	public void testCase3() {
		System.out.println("Perform Test Case 3");
	}

	
	//===================== Postcondition annotations =====================//

	@AfterMethod
	public void logout() {
		System.out.println("Logout from the app");
	}

	@AfterClass
	public void closeBrowser() {
		System.out.println("Close the Browser");
	}
	
	@AfterTest
	public void deleteAllCookies() {
		System.out.println("Delete all browser cookies");
	}
	
	@AfterSuite
	public void generateReport() {
		System.out.println("Generate Test Report");
	}
}
