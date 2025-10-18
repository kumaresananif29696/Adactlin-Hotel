package org.mainproject;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.SampleBase;

public class MainProjectLoginPojo extends SampleBase {
	
    public MainProjectLoginPojo()  {
    	PageFactory.initElements(driver, this);
	}
    
    public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLogin() {
		return login;
	}

	//private Web element
    @FindAll({
    	@FindBy(id="username"),
    	@FindBy(name="username"),
    	@FindBy(xpath="(//input[@class='login_input'])[1]")
    })
    private WebElement username;
    
    @FindAll({
    	@FindBy(name="password"),
    	@FindBy(id="password"),
    	@FindBy(xpath="(//input[@class='login_input'])[2]")
    })
    private WebElement password;
    
    @FindAll({
    	@FindBy(name="login"),
    	@FindBy(id="login"),
    	@FindBy(xpath="//input[@class='login_button']")
    })
    
    private WebElement login;
    
    @FindAll({
    	@FindBy(xpath="//td[@class='login_register']"), 
    	@FindBy(xpath="//a[text()='New User Register Here']")
    })
    
    private WebElement newuser;
    
    @FindAll({
    	@FindBy(xpath= "//select[@id='location']"),
    	@FindBy(xpath= "(select[@class='search_combobox'])[1]"),
    	@FindBy(xpath= "//option[text()='- Select Location -']")
    	
    })
    private WebElement Location;
    
    @FindAll({
    	
    	@FindBy(xpath= "//select[@id='hotels']"),
    	@FindBy(name= "hotels")
    })
    private WebElement hotel;
    
    public WebElement getLocation() {
		return Location;
	}

	public void setLocation(WebElement location) {
		Location = location;
	}

	public WebElement getHotel() {
		return hotel;
	}

	public void setHotel(WebElement hotel) {
		this.hotel = hotel;
	}

	public WebElement getRoomtype() {
		return roomtype;
	}

	public void setRoomtype(WebElement roomtype) {
		this.roomtype = roomtype;
	}

	public WebElement getNoofrooms() {
		return noofrooms;
	}

	public void setNoofrooms(WebElement noofrooms) {
		this.noofrooms = noofrooms;
	}

	public void setUsername(WebElement username) {
		this.username = username;
	}

	public void setPassword(WebElement password) {
		this.password = password;
	}

	public void setLogin(WebElement login) {
		this.login = login;
	}

	public void setNewuser(WebElement newuser) {
		this.newuser = newuser;
	}

	public void setGotoBuild2(WebElement gotoBuild2) {
		this.gotoBuild2 = gotoBuild2;
	}

	public void setFp(WebElement fp) {
		this.fp = fp;
	}

	@FindAll({
    	@FindBy(name="room_type"),
    	@FindBy(id="room_type")
    })
    private WebElement roomtype;
    
    @FindAll({
    	@FindBy(name="room_nos"),
    	@FindBy(id="room_nos")
    })
    private WebElement noofrooms;

    
    
    @FindAll({
    	@FindBy(xpath="//strong[text()='Go to Build 2 ']")
    })
    private WebElement gotoBuild2;
    
    public WebElement getGotoBuild2() {
		return gotoBuild2;
	}

	public WebElement getNewuser() {
		return newuser;
	}

	public WebElement getFp() {
		return fp;
	}

	@FindBy(xpath="//a[text()='Forgot Password?']")
    private WebElement fp;
		


@FindAll({@FindBy(name="datepick_in"),
	      @FindBy( id="datepick_in")
	
})
private WebElement checkindate;

@FindAll({@FindBy(name="datepick_out"),
    @FindBy( id= "datepick_out")})
private WebElement checkoutdate;

@FindAll({@FindBy(name="adult_room"),
    @FindBy( id= "adult_room")})
private WebElement adultRoom;

@FindAll({@FindBy(name="child_room"),
    @FindBy( id= "child_room")})
private WebElement ChildRoom;

@FindAll({
	@FindBy(xpath= "(//input[@class='reg_button'])[1]"),
	@FindBy(xpath="//input[@type='submit']")
})
 
private WebElement bookSearch;

@FindAll({
	@FindBy(xpath= "(//input[@class='reg_button'])[2]"),
	@FindBy(xpath="//input[@type='reset']")
})
private WebElement cancelSearch;

public WebElement getCheckindate() {
	return checkindate;
}

public void setCheckindate(WebElement checkindate) {
	this.checkindate = checkindate;
}

public WebElement getCheckoutdate() {
	return checkoutdate;
}

public void setCheckoutdate(WebElement checkoutdate) {
	this.checkoutdate = checkoutdate;
}

public WebElement getAdultRoom() {
	return adultRoom;
}

public void setAdultRoom(WebElement adultRoom) {
	this.adultRoom = adultRoom;
}

public WebElement getChildRoom() {
	return ChildRoom;
}

public void setChildRoom(WebElement childRoom) {
	ChildRoom = childRoom;
}

public WebElement getBookSearch() {
	return bookSearch;
}

public void setBookSearch(WebElement bookSearch) {
	this.bookSearch = bookSearch;
}

public WebElement getCancelSearch() {
	return cancelSearch;
}

public void setCancelSearch(WebElement cancelSearch) {
	this.cancelSearch = cancelSearch;
}

}