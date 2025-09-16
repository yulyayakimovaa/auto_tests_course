import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPath
{
    public static void main( String[] args )
    {

        WebDriver driver = new ChromeDriver();
        try {
            driver.get("http://suninjuly.github.io/find_xpath_form");
            Thread.sleep(1000);
            WebElement input1 = driver.findElement(By.tagName("input"));
            // найдёт первый input
            input1.sendKeys("Ivan");
            Thread.sleep(300);
            WebElement input2 = driver.findElement(By.name("last_name"));
            //Если элементов с таким name несколько → вернётся первый найденный.
            input2.sendKeys("Petrov");
            Thread.sleep(300);
            WebElement input3 = driver.findElement(By.className("city"));
            input3.sendKeys("Smolensk");
            Thread.sleep(300);
            WebElement input4 = driver.findElement(By.id("country"));
            input4.sendKeys("Russia");
            Thread.sleep(300);
            WebElement button = driver.findElement(By.xpath("//button[text()= 'Submit']") );
            button.click();
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }

    }
}

