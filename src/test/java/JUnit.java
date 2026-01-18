import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import java.util.List;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class JUnit {
    WebDriver driver;
    @BeforeAll
    public void setup(){
      driver=new ChromeDriver();
      driver.manage().window().maximize();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }
    @DisplayName("Check Display")
    @Test
    public void test(){
        driver.get("https://demoqa.com/");
        String titleactualName= driver.getTitle();
        String actualresult="DEMOQA";
        Assertions.assertEquals(titleactualName,actualresult);
    }
    @Test
    public void textbox(){
        driver.get("https://demoqa.com/text-box");
        driver.findElement(By.id("userName")).sendKeys("test");
        driver.findElement(By.cssSelector("[type=email]")).sendKeys("test@gmail.com");
        List<WebElement>element=driver.findElements(By.className("form-control"));
        element.get(2).sendKeys("Dhaka");
        element.get(3).sendKeys("Uttara");
        JavascriptExecutor javascriptExecutor=(JavascriptExecutor) driver;
        javascriptExecutor.executeScript("window.scroll(0,500)");
        driver.findElements(By.tagName("button")).get(1).click();

        List<WebElement> drive=driver.findElements(By.tagName("p"));
        String name=drive.get(0).getText();
        String email=drive.get(1).getText();
        String currentaddress=drive.get(2).getText();
        String permanentaddress=drive.get(3).getText();
        Assertions.assertTrue(name.contains("test"));
        Assertions.assertTrue(email.contains("test@gmail.com"));
        Assertions.assertTrue(currentaddress.contains("Dhaka"));
        Assertions.assertTrue(permanentaddress.contains("Uttara"));

    }
    @AfterAll
    public void teardown(){
        //driver.quit();

    }
}
