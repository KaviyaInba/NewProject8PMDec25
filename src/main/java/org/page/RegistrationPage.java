package org.page;

import org.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage extends BaseClass {

	public RegistrationPage() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//a[text()='Create new account']")
	private WebElement btncreate;
	
	@FindBy(name="firstname")
	private WebElement FirstName;
	
	@FindBy(name="lastname")
	private WebElement LastName;
		
	@FindBy(id="day")
	private WebElement selectDay;
	
	@FindBy(id="month")
	private WebElement selectMonth;
	
	@FindBy (id="year")
	private WebElement selectYear;
	
	@FindBy(xpath ="//input[@value='1']")
	private WebElement gender;
	
	@FindBy(name="reg_email__")
	private WebElement Email;
	
	@FindBy(name="reg_passwd__")
	private WebElement Newpassword;
	
	@FindBy(xpath ="//button[text()='Sign Up']")
	private WebElement Signup;

	
	//encapsulation
	
	public WebElement getBtncreate() {
		return btncreate;
	}

	public WebElement getFirstName() {
		return FirstName;
	}

	public WebElement getLastName() {
		return LastName;
	}
	
	

	public WebElement getSelectDay() {
		return selectDay;
	}

	public WebElement getSelectMonth() {
		return selectMonth;
	}

	public WebElement getSelectYear() {
		return selectYear;
	}

	public WebElement getgender() {
		return gender;
	}

	public WebElement getEmail() {
		return Email;
	}

	public WebElement getNewpassword() {
		return Newpassword;
	}
	
	public WebElement getSignup() {
		return Signup;
	}

		public void selectDay(String Day) {
		Select s = new Select(selectDay);
		s.selectByVisibleText(Day);
		}
		
		public void selectMonth(String Month) {
		Select s = new Select(selectMonth);
		s.selectByVisibleText(Month);
		}
	
	public void selectYear(String Year) {
	Select s = new Select(selectYear);
	s.selectByVisibleText(Year);

	}
	
}
