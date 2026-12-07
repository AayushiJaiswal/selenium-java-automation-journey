import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class Day06MouseKeyboardActions {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();

            //driver.get("https://the-internet.herokuapp.com/hovers");
            //driver.get("https://demoqa.com/buttons");
            //driver.get("https://the-internet.herokuapp.com/drag_and_drop");
            driver.get("https://the-internet.herokuapp.com/key_presses");

           Actions actions = new Actions(driver);

          /*  WebElement image = driver.findElement(
                    By.xpath("(//div[@class='figure'])[1]")
            );

            // Move mouse over the image
            actions.moveToElement(image).perform();

            // Print text displayed after hovering
            WebElement name = driver.findElement(
                    By.xpath("(//div[@class='figcaption']/h5)[1]")
            );

            System.out.println("User: " + name.getText());*/

           /* WebElement element = driver.findElement(By.id("element"));
            actions.doubleClick(element).perform();
            actions.contextClick(element).perform();
            actions.clickAndHold(element).perform();
            actions.release().perform();
            WebElement source = driver.findElement(By.id("source"));
            WebElement target = driver.findElement(By.id("target"));
            actions.dragAndDrop(source, target).perform();*/

          /*  // Double Click
            WebElement doubleClickButton =
                    driver.findElement(By.id("doubleClickBtn"));

            actions.doubleClick(doubleClickButton).perform();

            System.out.println(
                    driver.findElement(By.id("doubleClickMessage")).getText()
            );

            // Right Click
            WebElement rightClickButton =
                    driver.findElement(By.id("rightClickBtn"));

            actions.contextClick(rightClickButton).perform();

            System.out.println(
                    driver.findElement(By.id("rightClickMessage")).getText()
            );

*/

         /*   // Locate source and target
            WebElement source = driver.findElement(By.id("column-a"));
            WebElement target = driver.findElement(By.id("column-b"));

            // Before drag and drop
            System.out.println("Before:");
            System.out.println("A: " + source.getText());
            System.out.println("B: " + target.getText());

            // Perform drag and drop
            actions.dragAndDrop(source, target).perform();

            // After drag and drop
            System.out.println("After:");
            System.out.println("A: " + source.getText());
            System.out.println("B: " + target.getText());*/

            WebElement input =
                    driver.findElement(By.id("target"));


            // Enter text
            input.sendKeys("selenium");

            // Select all text using Ctrl + A
            actions.keyDown(Keys.CONTROL)
                    .sendKeys("a")
                    .keyUp(Keys.CONTROL)
                    .perform();

            // Replace selected text
            input.sendKeys("Java Automation");

            // Press Enter
            input.sendKeys(Keys.ENTER);

            // Print result
            String resultText = driver.findElement(By.id("result")).getText();

            System.out.println("Result: " + resultText);


        } finally {
            driver.quit();
        }

    }
}
