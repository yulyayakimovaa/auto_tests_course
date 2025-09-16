import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

import java.util.List;


public class Elements
{
    public static void main( String[] args )
    {

        WebDriver driver = new ChromeDriver();
        try {
            driver.get("http://suninjuly.github.io/huge_form.html");
            Thread.sleep(1000);
            List<WebElement> elements = driver.findElements(By.cssSelector("input[type='text']"));
            for(WebElement element : elements){
                element.sendKeys("Привет");
            }
            Thread.sleep(1000);
            WebElement button = driver.findElement(By.cssSelector("button.btn") );
            button.click();
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }

    }
}

