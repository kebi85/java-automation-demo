package part1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class FirstSeleniumTest {
    WebDriver driver;

    @BeforeClass
    public void  setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @AfterClass
    public void tearDown() throws InterruptedException {
        Thread.sleep(4000);
        driver.quit();
    }

    @Test
    public  void testLoggingIntoApplication() throws InterruptedException{
        Thread.sleep(2000);
        WebElement userName = driver.findElement(By.name("username") );
        WebElement password = driver.findElement(By.name("password") );
        WebElement loginBtn = driver.findElement(By.tagName("button"));
        userName.sendKeys("Admin");
        password.sendKeys("admin123");
        loginBtn.click();
        Thread.sleep(2000);
        WebElement dashboard = driver.findElement(By.tagName("h6"));
        Assert.assertEquals(dashboard.getText(),"Dashboard");

    }
}
