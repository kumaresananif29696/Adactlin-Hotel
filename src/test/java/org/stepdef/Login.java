package org.stepdef;

import org.mainproject.MainProjectLoginPojo;
import org.openqa.selenium.WebElement;

import com.base.SampleBase;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login extends SampleBase {

	@Given("Launch browser and max screen")
	public void launch_browser_and_max_screen() {
	    launchBrowser();
	    maxScreen();
	}

	@When("Launch URL")
	public void launch_URL() {
	    loadUrl("https://adactinhotelapp.com/");
	}

	@When("Enter Username")
	public void enter_Username() {
		MainProjectLoginPojo l = new MainProjectLoginPojo();
	    WebElement username = l.getUsername();
	    fill(username, "kumaresananif29696");
	}

	@When("Enter Password")
	public void enter_Password() {
	    MainProjectLoginPojo l = new MainProjectLoginPojo();
	    WebElement password = l.getPassword();
	    fill(password, "034JCU");
	}

	@When("Login Click")
	public void login_Click() {
		MainProjectLoginPojo l = new MainProjectLoginPojo();
		WebElement btn = l.getLogin();
		elementClick(btn);
	}

	@Then("Close Browser")
	public void close_Browser() {
		//pageClose();
	}
	
	}



