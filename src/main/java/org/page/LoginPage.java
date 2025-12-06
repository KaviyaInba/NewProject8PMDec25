package org.page;

import java.util.List;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseClass{
	
//	public void login() {
//		PageFactory.initElements(driver, this);
//	}
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	
	@CacheLookup
	@FindBys({@FindBy(id="email"),@FindBy(xpath="//input[contains(@name,'email')]")})
	private WebElement txtusername;
	

	@FindAll({@FindBy(id="pass"),@FindBy(xpath="//input[contains(@name,'pass')]")})
	private WebElement txtpassword;
	
	@FindBy(xpath="(//a[@role='button'])[2]")
	private WebElement btncreate;
	
	@FindBy(xpath="a[@role='button']")
	private List<WebElement> buttoncreate;
		
	@FindBy(name="login")
	private WebElement btnlogin;

	public WebElement getTxtUserName() {
		return txtusername;
	}

	public WebElement getTxtpassword() {
		return txtpassword;
	}

	public WebElement getBtnlogin() {
		return btnlogin;
	}
	
}
