package Selenium.Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class AxesXpath {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=15841266346234266341&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=1007786&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
       List<WebElement> elements = driver.findElements(By.xpath("//input[@id='twotabsearchtextbox']//following::a"));

       for(WebElement e: elements)
       {
           if(e.getText().equalsIgnoreCase("Bestsellers"))
           {e.click();}
       }
    }
}
