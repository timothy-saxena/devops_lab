import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Registration {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("http://localhost:8000");

        // Enter name
        driver.findElement(By.id("name"))
                .sendKeys("Timothy");

        // Enter email
        driver.findElement(By.id("email"))
                .sendKeys("timothy@gmail.com");

        // Enter phone
        driver.findElement(By.id("phone"))
                .sendKeys("9876543210");

        // Click Register
        driver.findElement(By.id("submit")).click();

        // Get result
        String result = driver.findElement(By.id("result"))
                .getText();

        System.out.println(result);

    }
}