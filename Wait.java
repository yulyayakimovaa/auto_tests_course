import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;


public class Wait
{
    public static String calc(double x) {
        double res = Math.log(Math.abs(12 * Math.sin(x)));
        return String.valueOf(res);
    }
    public static void main( String[] args )
    {

        WebDriver driver = new ChromeDriver();
        try {
            //каждый вызов команды(get,findElement) будет ждать неявно 10 секунда пока не появится элемент
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
            driver.get("http://suninjuly.github.io/explicit_wait2.html");
            WebElement price = driver.findElement(By.id("price"));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.textToBePresentInElement(price, "$100"));
            System.out.println("Цена появилась!");
            WebElement book = driver.findElement(By.cssSelector("button.btn") );
            book.click();
            WebElement element_x = driver.findElement(By.id("input_value"));
            String res = calc(Double.parseDouble(element_x.getText()));
            WebElement answer = driver.findElement(By.id("answer"));
            answer.sendKeys(res);
            WebElement submit = driver.findElement(By.id("solve"));
            submit.click();
            Thread.sleep(6000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }

    }
}

