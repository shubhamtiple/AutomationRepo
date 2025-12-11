package Selenium.Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
        driver.findElement(By.id("login1")).sendKeys("Shubham Tiple");

        // Locate by using the ClassName
        //driver.findElement(By.className("form-control")).sendKeys("12345");

        // linkText
        //driver.findElement(By.linkText("Forgot password?")).click();

        // cssSelector
        driver.findElement(By.cssSelector("input[type='password']")).sendKeys("Shubham");
    }
}
