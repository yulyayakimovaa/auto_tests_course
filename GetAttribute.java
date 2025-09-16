import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class GetAttribute
{
    public static String calc(double x) {
        double res = Math.log(Math.abs(12 * Math.sin(x)));
        return String.valueOf(res);
    }
    public static void main( String[] args )
    {

        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://suninjuly.github.io/get_attribute.html");
            Thread.sleep(1000);
            WebElement element_x = driver.findElement(By.cssSelector("#treasure"));
            String value_x = element_x.getAttribute("valuex");
            WebElement input = driver.findElement(By.cssSelector("#answer"));
            input.sendKeys(calc(Double.parseDouble(value_x)));
            WebElement robotCheckbox = driver.findElement(By.cssSelector("#robotCheckbox"));
            robotCheckbox.click();
            WebElement robotsRule = driver.findElement(By.cssSelector("#robotsRule"));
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

