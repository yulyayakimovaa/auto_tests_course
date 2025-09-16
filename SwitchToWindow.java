import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Set;
import java.util.concurrent.TimeUnit;


public class SwitchToWindow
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

            driver.get("https://suninjuly.github.io/redirect_accept.html");
            String window1 = driver.getWindowHandle();
            WebElement button = driver.findElement(By.cssSelector("button.btn") );
            button.click();
            Thread.sleep(1000);
            String window2 = null;
            //Метод getWindowHandles() возвращает Set
            Set<String> allWindows = driver.getWindowHandles();
            for (String window : allWindows) {
                if (!window.equals(window1)) {
                    window2 = window;
                    break;
                }
            }
            if (window2 != null) {
                driver.switchTo().window(window2); // переключаемся на второе окно
            }

            WebElement element_x = driver.findElement(By.id("input_value"));
            String res = calc(Double.parseDouble(element_x.getText()));
            WebElement answer = driver.findElement(By.id("answer"));
            answer.sendKeys(res);
            WebElement submit = driver.findElement(By.cssSelector("button.btn") );
            submit.click();
            Thread.sleep(6000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }

    }
}

