import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;


public class DropdownList
{
    public static void main( String[] args )
    {

        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://suninjuly.github.io/selects1.html");
            Thread.sleep(1000);
            WebElement element1 = driver.findElement(By.id("num1"));
            WebElement element2 = driver.findElement(By.id("num2"));
            Integer sum = Integer.parseInt(element1.getText()) + Integer.parseInt(element2.getText());
            WebElement dropdown = driver.findElement(By.id("dropdown"));
            Select select = new Select(dropdown);
            select.selectByVisibleText(String.valueOf(sum));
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

