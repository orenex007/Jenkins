import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo {
    @Test
    public void test01() {
        System.out.println("Hello Jenkins Project, How are You doing today?");
        System.out.println("Job Executed By Oren");
    }
    @Test
    public void test02(){
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        System.out.println("Title of WebPage is: " + driver.getTitle());
        System.out.println("URL of WebPage is: " + driver.getCurrentUrl());
        driver.quit();
    }
}
