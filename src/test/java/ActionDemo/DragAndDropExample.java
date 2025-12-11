package ActionDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropExample {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://demo.automationtesting.in/Static.html");
        Actions a = new Actions(driver);
        WebElement srcElement = driver.findElement(By.id("mongo"));
        WebElement descElement = driver.findElement(By.id("droparea"));
          // Drag and Drop
        a.dragAndDrop(srcElement, descElement).perform();
    }
}
