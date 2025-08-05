package elements;
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
 
public class Loginscreen {
	WebDriver driver;
	

public Loginscreen(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); // ✅ This initializes @FindBy elements
    }

	
	@FindBy(id = "user-name")
    private WebElement usernameField;
 
    @FindBy(id = "password")
    private WebElement passwordField;
 
    @FindBy(id = "login-button")
    private WebElement loginbutton;
	
	public WebElement getUsername() {
		return usernameField;
	}
	public void setUsername(String username) {
		usernameField.clear();
		usernameField.sendKeys(username);
	}
	public WebElement getPassword() {
		return passwordField;
	}
	public void setPassword(String password) {
		passwordField.clear();
		passwordField.sendKeys(password);
	}
	public WebElement getLoginbutton() {
		return loginbutton;
	}
	public void clickLogin() {
		loginbutton.click();
	}
	
	
	
}
 
 