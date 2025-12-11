package Selenium.Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SeleniumFirstProgram {
    public static void main(String[] args){
        ChromeOptions cp = new ChromeOptions();
        cp.setBinary("D:\\My_Project\\Data\\chrome-win64\\chrome-win64\\chrome.exe");
        //cp.addArguments("--headless");
        WebDriver driver = new ChromeDriver(cp);
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
       // driver.findElement(By.id(""));
        //driver.close();

    }
}
