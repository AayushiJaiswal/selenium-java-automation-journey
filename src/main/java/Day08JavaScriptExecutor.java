import org.openqa.selenium.WebDriver;
import java.lang.Thread;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

public class Day08JavaScriptExecutor {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            //driver.get("https://the-internet.herokuapp.com/");
          //  driver.get("https://the-internet.herokuapp.com/infinite_scroll");
           // driver.get("https://the-internet.herokuapp.com/large");
           // driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
            driver.get("https://the-internet.herokuapp.com/");

            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

          /*  // Get page title using JavaScript
            String title = (String) js.executeScript(
                    "return document.title;"
            );

            System.out.println("Page Title: " + title);

            // Get current URL using JavaScript
            String url = (String) js.executeScript(
                    "return document.URL;"
            );

            System.out.println("Current URL: " + url);*/

           /* // Scroll to bottom
            js.executeScript(
                    "window.scrollTo(0, document.body.scrollHeight);"
            );

            System.out.println("Scrolled to bottom!");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

// Scroll back to top
            js.executeScript(
                    "window.scrollTo(0, 0);"
            );

            System.out.println("Scrolled to top!");*/

           /* // Locate the table
            WebElement table = driver.findElement(By.id("large-table"));

// Scroll directly to the table
            js.executeScript(
                    "arguments[0].scrollIntoView(true);", table
            );

            System.out.println("Element is now visible!");*/

         /*   // Locate Add Element button
            WebElement addButton = driver.findElement(
                    By.xpath("//button[text()='Add Element']")
            );

            // Click using JavaScript
            js.executeScript(
                    "arguments[0].click();", addButton
            );

            System.out.println("JavaScript click successful!");

            // Verify that Delete button appears
            WebElement deleteButton = driver.findElement(
                    By.className("added-manually")
            );

            System.out.println(
                    "Delete button displayed: " +
                            deleteButton.isDisplayed()
            );*/

            // Set timeout for asynchronous script
            driver.manage().timeouts()
                    .scriptTimeout(java.time.Duration.ofSeconds(10));

            // Execute asynchronous JavaScript
            Object result = js.executeAsyncScript(
                    "var callback = arguments[arguments.length - 1];" +
                            "setTimeout(function() {" +
                            "callback('Async script completed!');" +
                            "}, 2000);"
            );

            System.out.println(result);



        } finally {
            driver.quit();
        }
    }
}
