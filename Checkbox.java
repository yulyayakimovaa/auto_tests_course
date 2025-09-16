import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Checkbox
{
    public static String calc(double x) {
        double res = Math.log(Math.abs(12 * Math.sin(x)));
        return String.valueOf(res);
    }
    public static void main( String[] args )
    {

        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://suninjuly.github.io/math.html");
            Thread.sleep(1000);
            WebElement x = driver.findElement(By.cssSelector("#input_value"));
            WebElement input = driver.findElement(By.cssSelector("#answer"));
            input.sendKeys(calc(Double.parseDouble(x.getText())));
            WebElement robotCheckbox = driver.findElement(By.cssSelector("[for=\"robotCheckbox\"]"));
            robotCheckbox.click();
            WebElement robotsRule = driver.findElement(By.cssSelector("[for=\"robotsRule\"]"));
            WebElement peopleRule = driver.findElement(By.id("peopleRule"));
            String attribute = peopleRule.getAttribute("checked");
            System.out.println("attribute value of people radio: " + attribute);
            Assert.assertEquals(attribute, "true", "People radio is not selected by default");
            robotsRule.click();

            WebElement button = driver.findElement(By.cssSelector("button.btn") );
            button.click();

            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }

    }
}

