package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeSwitch {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/frames");
        // Switch with name or id
//        driver.switchTo().frame("frame1");
//        WebElement e1= driver.findElement(By.xpath("//h1[text()='This is a sample page']"));
//        System.out.println(e1.getText());
        // Switch with web element
        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='frame1']")));
        WebElement e2= driver.findElement(By.xpath("//h1[text()='This is a sample page']"));
        System.out.println(e2.getText());
    }
}
