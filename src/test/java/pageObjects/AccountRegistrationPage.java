package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//input[@name='firstname']")
	WebElement txtFname;
	
	@FindBy(xpath="//input[@name='lastname']")
	WebElement txtLname;
	
	@FindBy(xpath="//input[@type='email']")
	WebElement txtEmail;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement txtTelephone;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement txtPass;
	
	@FindBy(xpath="//input[@name='confirm']")
	WebElement txtCnfmPass;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement chkPolicy;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement clkSub;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement cnfmMsg;
	
	public void setFirstName(String fname) {
		txtFname.sendKeys(fname);
	}
	
	public void setLastName(String lname) {
		txtLname.sendKeys(lname);
	}
	
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}
	
	public void setTelephone(String telephone) {
		txtTelephone.sendKeys(telephone);
	}
	
	public void setPassword(String pwd) {
		txtPass.sendKeys(pwd);
	}
	
	public void setConfirmPassword(String CnfmPwd) {
		txtCnfmPass.sendKeys(CnfmPwd);
	}
	
	public void clickPolicy() {
		chkPolicy.click();
	}
	
	public void clickContinue() {
		clkSub.click();
	}
	
	public String getConfirmationMessage() {
		try {
			return cnfmMsg.getText();
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}
	
	
	
	
	
	
	
	
	
	
	
}

