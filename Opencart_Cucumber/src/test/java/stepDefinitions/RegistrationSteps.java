package stepDefinitions;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import pageObjects.RegistrationPage;

public class RegistrationSteps {
	
	WebDriver driver;
	HomePage hp;
	LoginPage lp;
	MyAccountPage macc;
	RegistrationPage regPage;
	
	@Given("the user navigates to Register Account page")
	public void the_user_navigates_to_register_account_page() {
	    hp = new HomePage(BaseClass.getDriver());
	    hp.clickOnMyAccount();
	    hp.clickOnRegister();
	}

	@When("the user enters the details into below fields")
	public void the_user_enters_the_details_into_below_fields(DataTable dataTable) {
	    Map<String, String> map = dataTable.asMap(String.class, String.class);
	    regPage = new RegistrationPage(BaseClass.getDriver());
	    regPage.setFirstName(map.get("firstName"));
	    regPage.setLastName(map.get("lastName"));
	    regPage.setEmail(BaseClass.randomAlphaNumber()+"@gmail.com");
	    regPage.setTelephone(map.get("telephone"));
	    regPage.setPassword(map.get("password"));
	    regPage.setConfirmPassword(map.get("password"));
	}

	@When("the user select Privacy Policy")
	public void the_user_select_privacy_policy() {
		regPage.clickPrivacyPolicy();
	}

	@When("the user clicks on Continue button")
	public void the_user_clicks_on_continue_button() {
		regPage.clickContinue();
	}

	@Then("user account should get created successfully")
	public void user_account_should_get_created_successfully() {
	    String confmsg = regPage.getConfirmationMsg();
	    Assert.assertEquals(confmsg, "Your Account Has Been Created!");
	}
}
