package JavaScriptExecutorExample;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExecutorExample {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        // For downscroll
        js.executeScript("window.scrollBy(0, 2500)");

        Thread.sleep(3000);
        // For Upscroll
        js.executeScript("window.scrollBy(0, -2500)");
    }
}
