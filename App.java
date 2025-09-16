import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;


public class App
{
    public static void main( String[] args )
    {
        WebDriver driver = new ChromeDriver();

        //Метод get сообщает браузеру, что нужно открыть сайт по указанной ссылке
        driver.get("https://www.google.com/");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        //Метод findElement позволяет найти нужный элемент на сайте, указав путь к нему.
        //Метод принимает в качестве аргументов способ поиска и значение, по которому мы будем искать.
        WebElement element = driver.findElement(By.xpath("//textarea[@title='Поиск']"));
        //System.out.println(element.getAttribute("class"));
        //WebElement element_1 = driver.findElement(By.xpath("//a[text()='Картинки']"));
        //System.out.println(element_1.getText());
        //element.click();
        

    }
}
