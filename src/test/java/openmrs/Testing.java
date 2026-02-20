package openmrs;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.*;

public class Testing {

    WebDriver driver;

    @BeforeTest
    @Parameters("browser")
    public void setup(String browser) {

        if(browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        else if(browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        else {
            driver = new EdgeDriver();
        }
    }

    @BeforeMethod
    public void url() {
        driver.get("https://o3.openmrs.org/openmrs/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(priority = 1)
    public void title() {
        String expectedTitle = "OpenMRS";
        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains(expectedTitle));
    }

    @Test(priority = 2)
    public void login() {
        driver.findElement(By.id("username")).sendKeys("malavika");
        driver.findElement(By.id("password")).sendKeys("malavika@02");
        driver.findElement(By.id("loginButton")).click();
    }

    @Test(priority = 3)
    public void invalidLogin() {
        driver.findElement(By.id("username")).sendKeys("wrong");
        driver.findElement(By.id("password")).sendKeys("wrong");
        driver.findElement(By.id("loginButton")).click();
    }

    @Test(priority = 4)
    public void forgotPassword() {
        driver.findElement(By.xpath("//a[contains(text(),'Forgot')]")).click();
    }

    @Test(priority = 5)
    public void languageDropdown() {
        Select lang = new Select(driver.findElement(By.id("locale")));
        lang.selectByVisibleText("English (United Kingdom)");
    }

    @AfterTest
    public void close() {
        driver.quit();
    }
}
