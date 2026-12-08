import java.time.Duration;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Day07WaitsInSelenium {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

          /*  // Create Explicit Wait
            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(10));

            // Click Start button
            driver.findElement(By.cssSelector("#start button")).click();

            // Wait until Hello World becomes visible
            WebElement result = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("finish")
                    )
            );

            System.out.println("Result: " + result.getText());*/

            // Click Start button
            driver.findElement(By.cssSelector("#start button")).click();

            // Create Fluent Wait
            FluentWait<WebDriver> wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(20))
                    .pollingEvery(Duration.ofSeconds(2))
                    .ignoring(NoSuchElementException.class);

            // Wait until element becomes visible
            WebElement result = wait.until(
                    d -> {
                        WebElement element =
                                d.findElement(By.id("finish"));

                        return element.isDisplayed() ? element : null;
                    }
            );

            System.out.println("Result: " + result.getText());

        } finally {
            driver.quit();
        }
    }
}