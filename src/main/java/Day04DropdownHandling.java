import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Day04DropdownHandling {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/dropdown");

            WebElement dropdownElement =
                    driver.findElement(By.id("dropdown"));

            Select dropdown = new Select(dropdownElement);

            // Select by visible text
            dropdown.selectByVisibleText("Option 1");

            // Select by value
            dropdown.selectByValue("2");

            // Select by index
            dropdown.selectByIndex(1);

            // Print all available options
            for (WebElement option : dropdown.getOptions()) {
                System.out.println(option.getText());
            }

            // Print currently selected option
            System.out.println(
                    "Selected: " +
                            dropdown.getFirstSelectedOption().getText()
            );

        } finally {
            driver.quit();
        }
    }
}