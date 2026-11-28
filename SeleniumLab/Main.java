import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://mgit.ac.in");

        System.out.println("MGIT Opened");
        System.out.println(driver.getTitle());

    }
}
