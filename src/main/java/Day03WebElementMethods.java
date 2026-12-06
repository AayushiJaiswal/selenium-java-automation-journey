import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Day03WebElementMethods {
    public static void main(String [] args){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
       // driver.get("https://the-internet.herokuapp.com/login");

        // Enter incorrect username first
        //driver.findElement(By.id("username"))
         //       .sendKeys("wronguser");

        // Clear the incorrect username
       // driver.findElement(By.id("username"))
            //    .clear();

        // Enter correct username
      //  driver.findElement(By.id("username"))
          //      .sendKeys("tomsmith");

        // Enter password
       // driver.findElement(By.id("password"))
           //     .sendKeys("SuperSecretPassword!");

        // Click login button
       // driver.findElement(By.className("radius"))
        //        .click();

        // Read success message heading
       // String heading = driver.findElement(By.tagName("h2"))
           //     .getText();

       // System.out.println("Page Heading: " + heading);
        // Locate username field
        //WebElement username = driver.findElement(By.id("username"));

        // getAttribute()
        //System.out.println("Username type: "
         //       + username.getAttribute("type"));

        // isDisplayed()
       // System.out.println("Username visible: "
          //      + username.isDisplayed());

        // isEnabled()
       // System.out.println("Username enabled: "
          //      + username.isEnabled());

        // Check password field
       // WebElement password = driver.findElement(By.id("password"));

       // System.out.println("Password type: "
          //      + password.getAttribute("type"));

        // Check login button
      //  WebElement loginButton = driver.findElement(By.className("radius"));

       // System.out.println("Login button enabled: "
           //     + loginButton.isEnabled());


        try {
            driver.get("https://the-internet.herokuapp.com/checkboxes");

            // Locate first checkbox
            WebElement checkbox1 = driver.findElement(
                    By.xpath("(//input[@type='checkbox'])[1]"));

            // Check initial status
            System.out.println("Before click: "
                    + checkbox1.isSelected());

            // Select checkbox if not selected
            if (!checkbox1.isSelected()) {
                checkbox1.click();
            }

            // Check status after click
            System.out.println("After click: "
                    + checkbox1.isSelected());

        } finally {
            driver.quit();
        }
    }
}
