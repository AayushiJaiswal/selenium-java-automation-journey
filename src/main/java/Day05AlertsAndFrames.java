import org.openqa.selenium.Alert;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day05AlertsAndFrames {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();

          //  driver.get("https://the-internet.herokuapp.com/iframe");
            driver.get("https://the-internet.herokuapp.com/windows");
            // Simple Alert
            //driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

            /*Alert alert = driver.switchTo().alert();
            System.out.println("Alert: " + alert.getText());
            alert.accept();

            // Confirmation Alert
            driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

            alert = driver.switchTo().alert();
            System.out.println("Confirm: " + alert.getText());
            alert.dismiss();

            // Prompt Alert
            driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

            alert = driver.switchTo().alert();
            alert.sendKeys("Hello Selenium");
            alert.accept();*/

          /* // Switch to iframe
            driver.switchTo().frame("mce_0_ifr");

            // Locate editor
            WebElement editor = driver.findElement(By.id("tinymce"));

            // Clear existing text
            editor.clear();

            // Enter new text
            editor.sendKeys("Learning Selenium Frames");

            System.out.println("Text entered successfully!");

            // Switch back to main page
            driver.switchTo().defaultContent();*/

            // Store parent window ID
            String parentWindow = driver.getWindowHandle();

            System.out.println("Parent Window: " + parentWindow);

            // Click to open new window
            driver.findElement(By.linkText("Click Here")).click();

            // Get all window IDs
            Set<String> windows = driver.getWindowHandles();

            System.out.println("Total Windows: " + windows.size());

            // Switch to child window
            for (String window : windows) {

                if (!window.equals(parentWindow)) {
                    driver.switchTo().window(window);

                    System.out.println("Child Title: " + driver.getTitle());
                }
            }

            // Switch back to parent
            driver.switchTo().window(parentWindow);

            System.out.println("Parent Title: " + driver.getTitle());



        } finally {
            driver.quit();
        }
        }
}
