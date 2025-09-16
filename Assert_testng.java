import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Assert_testng
{
    public static void main( String[] args )
    {

        WebDriver driver = new ChromeDriver();
        try {
            driver.get("http://suninjuly.github.io/registration1.html");
            Thread.sleep(1000);
            WebElement input1 = driver.findElement(By.tagName("input"));
            // найдёт первый input
            input1.sendKeys("Ivan");
            Thread.sleep(300);
            WebElement input2 = driver.findElement(By.xpath("//input[contains(@placeholder, 'last')]"));
            //Если элементов с таким name несколько → вернётся первый найденный.
            input2.sendKeys("Petrov");
            Thread.sleep(300);
            WebElement input3 = driver.findElement(By.xpath("//input[contains(@placeholder, 'email')]"));
            input3.sendKeys("yul@mail.ru");
            Thread.sleep(300);
            WebElement input4 = driver.findElement(By.xpath("//input[contains(@placeholder, 'phone')]"));
            input4.sendKeys("89200070927");
            Thread.sleep(300);
            WebElement input5 = driver.findElement(By.xpath("//input[contains(@placeholder, 'address')]"));
            input5.sendKeys("Smolensk");
            Thread.sleep(300);

            WebElement button = driver.findElement(By.xpath("//button[text()= 'Submit']") );
            button.click();
            Thread.sleep(1000);

            WebElement element_text = driver.findElement(By.xpath("//h1[contains(text(), 'successfully')]"));
            String text = element_text.getText();
            Assert.assertEquals(text, "Congratulations! You have successfully registered!",  "Тексты не совпали!");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }

    }
}

