import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class SendKeysFILE
{
    public static void main( String[] args )
    {

        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://suninjuly.github.io/file_input.html");
            Thread.sleep(1000);
            WebElement input1 = driver.findElement(By.tagName("input"));
            // найдёт первый input
            input1.sendKeys("Ivan");
            WebElement input2 = driver.findElement(By.xpath("//input[contains(@placeholder, 'last')]"));
            //Если элементов с таким name несколько → вернётся первый найденный.
            input2.sendKeys("Petrov");
            WebElement input3 = driver.findElement(By.xpath("//input[contains(@placeholder, 'email')]"));
            input3.sendKeys("yul@mail.ru");
            WebElement input_file =driver.findElement(By.cssSelector("input[type='file']"));
            input_file.sendKeys("C:\\Users\\yulya\\sendKeys.txt");
            WebElement button = driver.findElement(By.cssSelector("button.btn") );
            button.click();
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }

    }
}

