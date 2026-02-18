package stepDef;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import driverSetup.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ParabankStepDefinitions extends DriverFactory {

//	public WebDriver driver = new ChromeDriver();

	
	@Given ("launch the application")
	public void launch_the_application()
	{
//		driver = new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://parabank.parasoft.com/");
//		driver.manage().window().maximize();
		System.out.println("Application is launched");
	}
	
	@When ("enter the username and password")
	public void enter_the_username_and_password()
	{
		driver.findElement(By.name("username")).sendKeys("john");
		driver.findElement(By.name("password")).sendKeys("demo");

	}
	
	@When ("click on login button")
	public void click_on_login_button()
	{
		driver.findElement(By.xpath("//input[@value='Log In']")).click();
		System.out.println("Login button is clicked");
	}
	
	@Then ("display account overview page")
	public void display_account_overview_page()
	{
		String accountsOverviewPageTitle = driver.getTitle();
		Assert.assertEquals(accountsOverviewPageTitle, "ParaBank | Accounts Overview");
		
		System.out.println("Passed");
	}

	@Then ("logout the application")
	public void logout_the_application()
	{
		driver.findElement(By.xpath("//a[text()='Log Out']")).click();
		System.out.println("Logout of the application");
	}
	
	@Then ("close the application")
	public void close_the_application()
	{
		driver.quit();
		System.out.println("Application is closed");
	}

	@When("click on open account option")
	public void click_on_open_account_option()
	{
	   driver.findElement(By.xpath("//a[text()='Open New Account']")).click();
	   System.out.println("Page navigated to Open new account");
	}
	
	@When("click on open new account button")
	public void click_on_open_new_account_button()
	{
		driver.findElement(By.xpath("//input[@value='Open New Account']")).click();
		System.out.println("New account button is clicked");
	}
	
	@Then("new account is created")
	public void new_account_is_created()
	{
		String accountDetails = driver.findElement(By.xpath("(//p)[6]")).getText();
		System.out.println("New account is created "+accountDetails);
		
	}

	@When("enter the username as {string} and password as {string}")
	public void enter_the_username_as_and_password_as(String username, String password)
	{
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
	}
	@Then("validate error message")
	public void validate_error_message()
	{
		String errorMessage = driver.findElement(By.xpath("//p[@class='error']")).getText();
		System.out.println("Error message is: "+errorMessage);
	}
	
	@Given("user is navigationg to signup page")
	public void user_is_navigationg_to_signup_page() 
	{
		driver.navigate().to("https://parabank.parasoft.com/parabank/register.htm");
	}
	
	@When("user entered signup details")
	public void user_entered_signup_details(io.cucumber.datatable.DataTable dataTable)
	{
		   List<List<String>> obj = dataTable.asLists();
		   driver.findElement(By.id("customer.firstName")).sendKeys(obj.get(0).get(0));
		   driver.findElement(By.id("customer.lastName")).sendKeys(obj.get(0).get(1));
		   driver.findElement(By.id("customer.address.street")).sendKeys(obj.get(0).get(2));
		   driver.findElement(By.id("customer.address.city")).sendKeys(obj.get(0).get(3));
		   driver.findElement(By.id("customer.address.state")).sendKeys(obj.get(0).get(4));
		   driver.findElement(By.id("customer.address.zipCode")).sendKeys(obj.get(0).get(5));
		   driver.findElement(By.id("customer.phoneNumber")).sendKeys(obj.get(0).get(6));
		   driver.findElement(By.id("customer.ssn")).sendKeys(obj.get(0).get(7));
		   driver.findElement(By.id("customer.username")).sendKeys(obj.get(0).get(8));
		   driver.findElement(By.id("customer.password")).sendKeys(obj.get(0).get(9));
		   driver.findElement(By.id("repeatedPassword")).sendKeys(obj.get(0).get(10));

	}
	
	@Then("click on register button")
	public void click_on_register_button()
	{
		driver.findElement(By.xpath("//input[@value='Register']")).click();
	}
	
	@Then("validate successful registration message")
	public void validate_successful_registration_message()
	{
		String successMessage = driver.findElement(By.xpath("//p[text()='Your account was created successfully. You are now logged in.']")).getText();
		System.out.println("Success message is: "+successMessage);
	}
	
	@When("enter first name as {string} and last name as {string}")
	public void enter_first_name_as_and_last_name_as(String firstname, String lastname)
	{
		   driver.findElement(By.id("customer.firstName")).sendKeys(firstname);
		   driver.findElement(By.id("customer.lastName")).sendKeys(lastname);
	}
	
	@When("enter address as {string}, city as {string}, state as {string} and zip code as {string}")
	public void enter_address_as_city_as_state_as_and_zip_code_as(String address, String city, String state, String zipcode)
	{
		   driver.findElement(By.id("customer.address.street")).sendKeys(address);
		   driver.findElement(By.id("customer.address.city")).sendKeys(city);
		   driver.findElement(By.id("customer.address.state")).sendKeys(state);
		   driver.findElement(By.id("customer.address.zipCode")).sendKeys(zipcode);
	}
	
	@When("enter phone number as {string}")
	public void enter_phone_number_as(String phonenum)
	{
		   driver.findElement(By.id("customer.phoneNumber")).sendKeys(phonenum);

	}
	
	@When("enter SSN as {string}")
	public void enter_ssn_as(String ssn)
	{
		   driver.findElement(By.id("customer.ssn")).sendKeys(ssn);

	}
	
	@When("enter username as {string}, password as {string} and confirm password as {string}")
	public void enter_username_as_password_as_and_confirm_password_as(String username, String password, String repeatpassword)
	
	{
		   driver.findElement(By.id("customer.username")).sendKeys(username);
		   driver.findElement(By.id("customer.password")).sendKeys(password);
		   driver.findElement(By.id("repeatedPassword")).sendKeys(repeatpassword);
	}

}
