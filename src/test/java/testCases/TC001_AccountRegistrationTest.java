package testCases;

import org.testng.annotations.Test;
import org.testng.Assert;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

	@Test(groups= {"Sanity","Regression","Master"})
	public void verify_account_registration() {
		
		logger.info("---Starting TC001_AccountRegistrationTest---");
		
		try {
		
		HomePage hp=new HomePage(driver);
			
		//--static test data--
		hp.clickMyAcc();
		logger.info("---My Account has been clicked---");
	
		hp.clickRegister();
		logger.info("---Register has been clicked---");
		
		AccountRegistrationPage regis=new AccountRegistrationPage(driver);
		
		/*
		 --static test data--
		regis.setFirstName("John");
		regis.setLastName("David");
		regis.setEmail("john6512732@gmail.com");
		regis.setTelephone("9264329362");
		regis.setPassword("xyz1234");
		regis.setConfirmPassword("xyz1234");
		
		regis.clickPolicy();
		regis.clickContinue();
		*/
		
		regis.setFirstName(randomeString());
		regis.setLastName(randomeString());
		regis.setEmail(randomeString()+"@gmail.com");
		regis.setTelephone(randomeNumber());
		
		String password=randomeAlphaNumeric();
		
		regis.setPassword(password);
		regis.setConfirmPassword(password);
		
		regis.clickPolicy();
		regis.clickContinue();
		
		logger.info("---Validating Confirmation Message---");
		String endMsg=regis.getConfirmationMessage();
		
		if(endMsg.equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		}
		else {
			logger.error("Test failed");
			logger.debug("Debug logs");
			Assert.assertTrue(false);
		}
		}
		
		catch(Exception e) {
			Assert.fail();
		}
		
		logger.info("---Finished TC001_AccountRegistrationTest---");
		
	}

	
	
	
	
	
	
	
	
	
	
	
}
