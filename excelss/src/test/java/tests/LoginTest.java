package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import utils.ExcelUtils;

import java.time.Duration;

public class LoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    @DataProvider(name = "excelData")
    public Object[][] getData() {
           String excelPath =  "C:/Users/islam/Downloads/LoginData.xlsx";
        return ExcelUtils.getData(excelPath, "الورقة1");
    }

    @Test(dataProvider = "excelData")
    public void loginTest(String username, String password) throws InterruptedException {

        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("submit")).click();

        if (!username.equals("student")) {
            String error = driver.findElement(By.id("error")).getText();
            Assert.assertTrue(
                    error.contains("Your username is invalid!") ||
                            error.contains("Incorrect username"),
                    "Error message for wrong username is incorrect!"
            );
        }
        else if (password.isEmpty()) {
            String error = driver.findElement(By.id("error")).getText();
            Assert.assertTrue(error.contains("Your password is invalid!"));
        }
        else if (!password.equals("Password123")) {
            String error = driver.findElement(By.id("error")).getText();
            Assert.assertTrue(error.contains("Your password is invalid!"));
        }
        else {

            String message = driver.findElement(By.tagName("h1")).getText();
            Assert.assertEquals(message, "Logged In Successfully");
        }Thread.sleep(2000);

    }
    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
