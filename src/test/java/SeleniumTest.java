import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class SeleniumTest {

    @Test
    public void testCheckoutSuccess() {
        System.setProperty("webdriver.gecko.diver", System.getProperty("user.dir") + "/driver/geckodriver.exe");
        WebDriver driver = new FirefoxDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();

        // 1. Buka web
        driver.get("https://www.saucedemo.com/");

        // 2. Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // 3. Pilih produk Sauce Labs Backpack
        driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']/ancestor::div[@class='inventory_item']//button")).click();

        // 4. Klik icon keranjang
        driver.findElement(By.className("shopping_cart_link")).click();

        // 5. Klik checkout
        driver.findElement(By.id("checkout")).click();

        // 6. Isi form Your Information
        driver.findElement(By.id("first-name")).sendKeys("Leonardo");
        driver.findElement(By.id("last-name")).sendKeys("QA");
        driver.findElement(By.id("postal-code")).sendKeys("12345");

        // 7. Klik Continue
        driver.findElement(By.id("continue")).click();

        // 8. Klik Finish
        driver.findElement(By.id("finish")).click();

        // 9. Verify Thank you message
        WebElement confirmation = driver.findElement(By.className("complete-header"));
        Assert.assertEquals(confirmation.getText(), "Thank you for your order!");

        driver.quit();
    }
}