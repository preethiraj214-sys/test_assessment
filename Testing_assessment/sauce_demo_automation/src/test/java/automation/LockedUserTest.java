package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LockedUserTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com");

        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        Thread.sleep(1000);

        String error =
                driver.findElement(By.cssSelector("h3[data-test='error']")).getText();

        System.out.println("Error Message: " + error);

        if(error.contains("locked out")) {
            System.out.println("Locked User Test Passed");
        } else {
            System.out.println("Test Failed");
        }

        driver.quit();
    }
}