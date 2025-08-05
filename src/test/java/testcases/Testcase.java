package testcases;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import common.Browserfactory;
import elements.Loginscreen;

public class Testcase {

    WebDriver driver;
    Loginscreen login;

    @BeforeMethod
    public void setup() {
        driver = Browserfactory.startBrowser();
        login = new Loginscreen(driver);
    }

    @Test
    public void loginUsingExcelData() throws Exception {
        String filePath = "C:\\Users\\s-karthikeyan2\\OneDrive - HCL TECHNOLOGIES LIMITED\\Documents\\testdata2.xlsx";
        List<String[]> credentials = Exceltestcases.getLoginData(filePath);


        for (String[] cred : credentials) {
            String username = cred[0];
            String password = cred[1];
            System.out.println(username);
            System.out.print(password);
            login.setUsername(username);
            login.setPassword(password);
            login.clickLogin();

            // Optional: Add validation or logout
            driver.navigate().refresh(); // Reset for next login
        }
   }
}
