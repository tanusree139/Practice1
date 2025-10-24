package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPg {
	
public WebDriver driver1;
	
	public LoginPg(WebDriver driver2)
	{
		driver1=driver2;
		PageFactory.initElements(driver2,this);
	}
	
	@FindBy(id="Email")
	WebElement txtEmail;
	
	@FindBy(id="Password")
	WebElement txtPassword;
	
	@FindBy(className="button-1 login-button") // https://www.youtube.com/watch?v=d56lRIAwQEI&t=189s   -- video link
	WebElement txtbtn;
	
	public void setUserName(String user)
	{
		txtEmail.sendKeys(user);
	}
	
	public void setPassowrd(String pwd1)
	{
		txtPassword.sendKeys(pwd1);
	}
	
	public void clickLogin()
	{
		txtbtn.click();
	}



}
