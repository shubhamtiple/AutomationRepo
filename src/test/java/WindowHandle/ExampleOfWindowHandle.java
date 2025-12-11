package WindowHandle;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class ExampleOfWindowHandle {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.letskodeit.com/practice");
        driver.findElement(By.id("openwindow")).click();
        String window = driver.getWindowHandle();
        System.out.println(window);

        Set<String> windows = driver.getWindowHandles();
        System.out.println(windows);
        System.out.println(driver.getTitle());
        driver.quit();
    }
}
