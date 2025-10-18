package org.stepdef;

import org.mainproject.MainProjectLoginPojo;
import org.openqa.selenium.WebElement;

import com.base.SampleBase;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BookingPage extends SampleBase{
	
	@Given("to lauch the web browser")
	public void to_lauch_the_web_browser() {
	   
	}
	
	
	@When("To select the location")
	public void to_select_the_location() {
		
		MainProjectLoginPojo m = new MainProjectLoginPojo();
		WebElement location = m.getLocation();
		dropDown(location, 1);
	}


	@When("To select the Hotel")
	public void to_select_the_Hotel() {
	    
	}

	@When("To select the Rooms type")
	public void to_select_the_Rooms_type() {
	    
	}

	@When("To select No of Rooms")
	public void to_select_No_of_Rooms() {
	    
	}

	@When("To select the {int}\\/{int}\\/{int} locationcheckindate")
	public void to_select_the_locationcheckindate(String Datein) {
	    
		MainProjectLoginPojo m = new MainProjectLoginPojo();
		WebElement checkindate = m.getCheckindate();
		String checkin = checkindate.getText();
		fill(checkindate, checkin);
		
	}
	
	@When("To select the {int}\\/{int}\\/{int}locationcheckoutdate")
    public void to_select_the_locationcheckoutdate(String Dateout) {
		MainProjectLoginPojo m = new MainProjectLoginPojo();
		WebElement checkoutdate = m.getCheckoutdate();
		String checkout = checkoutdate.getText();
		fill(checkoutdate, checkout);
	}

	@When("To select the Adultrooms")
	public void to_select_the_Adultrooms() {
	    
	}

	@When("To select the Childrooms")
	public void to_select_the_Childrooms() {
		
	}

	@When("To select the search option")
	public void to_select_the_search_option() {
	    
	}

	@Then("To Quit the Browser")
	public void to_Quit_the_Browser() {
	     
	}

	
	

}
