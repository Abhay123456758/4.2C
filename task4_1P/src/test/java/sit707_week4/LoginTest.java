import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LoginTest {

    WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.bunnings.com.au/login");
    }

    @Test
    public void testInvalidLogin() {
        driver.findElement(By.id("email")).sendKeys("wrong@gmail.com");
        driver.findElement(By.id("password")).sendKeys("wrongpass");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("login"));
    }

    @Test
    public void testEmptyLogin() {
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("login"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}