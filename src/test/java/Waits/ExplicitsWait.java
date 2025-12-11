package Waits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitsWait {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.selenium.dev/selenium/web/dynamic.html");
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));

        driver.findElement(By.id("reveal")).click();
wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("revealed")))).click();
        WebElement ele = driver.findElement(By.id("revealed"));
        ele.sendKeys("Shubham tiple");
        driver.close();
    }
}
