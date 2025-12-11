package WindowHandle;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class WindowHandlesExampleScenario {
    public  static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.letskodeit.com/practice");
        driver.findElement(By.xpath("//button[@id='openwindow']")).click();
        String parent = driver.getWindowHandle();
        Set<String> childs = driver.getWindowHandles();
        for(String s:childs)
        {
            if(!s.contentEquals(parent))// to check child window
            {
                // switch to child window and click on interview link and get title
                driver.switchTo().window(s);
                driver.findElement(By.linkText("INTERVIEW")).click();
                System.out.println( driver.getTitle());
                driver.close();
            }
        }

        // Switch back to parent window and gettitle and close parent window
        driver.switchTo().window(parent);
        System.out.println(driver.getTitle());
        Thread.sleep(2000);
        driver.close();

    }
}
