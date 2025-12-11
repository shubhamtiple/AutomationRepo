package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class IframeExample {
    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/frames");
        List<WebElement> listIframe = driver.findElements(By.tagName("iframe"));
         var size = listIframe.size();
        System.out.println(size);
        for(WebElement a : listIframe)
        {
            System.out.println(a);
        }

    }
}
