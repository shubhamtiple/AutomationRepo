package ActionDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardExample {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();
        WebElement textbox = driver.findElement(By.name("q"));
        Actions a = new Actions(driver);
        // Want send T shirt for men in capital
        a.moveToElement(textbox).click(textbox).keyDown(Keys.SHIFT).sendKeys("t shirt for men")
                .keyUp(Keys.SHIFT).sendKeys(Keys.ENTER)
        .perform();
    }
}
