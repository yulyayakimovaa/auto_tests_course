import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class ExecuteJS
{
    public static String calc(double x) {
        double res = Math.log(Math.abs(12 * Math.sin(x)));
        return String.valueOf(res);
    }
    public static void main( String[] args )
    {

        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://SunInJuly.github.io/execute_script.html");
            Thread.sleep(1000);
            WebElement elementX = driver.findElement(By.id("input_value"));
            String res = calc(Double.parseDouble(elementX.getText()));
            WebElement answer = driver.findElement(By.id("answer"));
            JavascriptExecutor js = (JavascriptExecutor)driver;
            js.executeScript("arguments[0].scrollIntoView(true);",answer);
            answer.sendKeys(res);
            WebElement robotCheckbox = driver.findElement(By.id("robotCheckbox"));
            robotCheckbox.click();
            WebElement robotsRule = driver.findElement(By.id("robotsRule"));
            robotsRule.click();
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

