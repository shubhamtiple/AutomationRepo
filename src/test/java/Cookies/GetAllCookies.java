package Cookies;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class GetAllCookies {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tcs.com/");

        Set<Cookie> allcookie=  driver.manage().getCookies();
        for(Cookie c:allcookie)
        {
            System.out.println(c);
        }
    }
}
