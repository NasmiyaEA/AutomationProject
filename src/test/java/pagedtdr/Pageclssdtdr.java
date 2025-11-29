package pagedtdr ;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pageclssdtdr {
	WebDriver driver;
	@FindBy(id="email")
	WebElement fbmail;
	@FindBy(id="pass")
	WebElement fbPassword;
	@FindBy(name="login")
	WebElement fbloginbutton;
	
	public Pageclssdtdr(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void setValues(String email,String password )
	{
		fbmail.sendKeys(email);
		fbPassword.sendKeys(password);
	}
	public void login()
	{
		fbloginbutton.click();
	}

}