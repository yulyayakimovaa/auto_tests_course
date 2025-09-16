import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;


public class SendKeys
{
    public static void main( String[] args )
    {

        WebDriver driver = new ChromeDriver();
        try {
            driver.get("http://suninjuly.github.io/find_link_text");
            Thread.sleep(1000);
            //valueOf преобразует число в строку
            String result = String.valueOf((long)Math.ceil(Math.pow(Math.PI, Math.E) * 10000));
            WebElement input = driver.findElement(By.linkText(result));
            input.click();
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
            WebElement button = driver.findElement(By.cssSelector("button.btn") );
            button.click();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }

    }
}

