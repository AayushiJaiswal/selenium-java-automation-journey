# Day 4 – Dropdown Handling in Selenium WebDriver

## 1. What is a Dropdown?

A dropdown is a UI element that allows users to select one or more options from a predefined list.

Examples:
- Selecting a country
- Selecting a city
- Selecting a payment method
- Selecting a job role

In Selenium, dropdowns are mainly handled in two ways:
1. Standard HTML Dropdown
2. Custom Dropdown

---

## 2. What is the Select Class?

Selenium provides the `Select` class to handle standard HTML dropdowns.

It works only with HTML `<select>` elements.

### Import Statement

```java
import org.openqa.selenium.support.ui.Select;
```

### Creating a Select Object

```java
WebElement dropdownElement = driver.findElement(By.id("dropdown"));

Select dropdown = new Select(dropdownElement);
```

Here:
- `WebElement` identifies the dropdown.
- `Select` provides methods to interact with it.

---

## 3. Methods of Select Class

### A. selectByVisibleText()

Selects an option using the text visible to the user.

```java
dropdown.selectByVisibleText("Option 1");
```

### B. selectByValue()

Selects an option using its HTML value attribute.

```java
dropdown.selectByValue("2");
```

Example HTML:

```html
<option value="2">Option 2</option>
```

### C. selectByIndex()

Selects an option using its index position.

```java
dropdown.selectByIndex(1);
```

Important:
- Indexing starts from 0.
- Index 0 represents the first option.

---

## 4. Getting All Dropdown Options

The `getOptions()` method returns all available options in a dropdown.

```java
List<WebElement> options = dropdown.getOptions();

for (WebElement option : options) {
    System.out.println(option.getText());
}
```

Required import:

```java
import java.util.List;
```

---

## 5. Getting the Selected Option

The `getFirstSelectedOption()` method returns the currently selected option.

```java
String selectedOption =
        dropdown.getFirstSelectedOption().getText();

System.out.println("Selected: " + selectedOption);
```

---

## 6. Checking Multiple Selection

The `isMultiple()` method checks whether a dropdown supports selecting multiple options.

```java
System.out.println(dropdown.isMultiple());
```

Output:
- `true` – Multiple options can be selected.
- `false` – Only one option can be selected.

---

## 7. Methods for Multi-Select Dropdowns

These methods are useful when a dropdown allows multiple selections.

### A. getAllSelectedOptions()

Returns all currently selected options.

```java
for (WebElement option : dropdown.getAllSelectedOptions()) {
    System.out.println(option.getText());
}
```

### B. deselectByVisibleText()

```java
dropdown.deselectByVisibleText("Option 1");
```

### C. deselectByValue()

```java
dropdown.deselectByValue("1");
```

### D. deselectByIndex()

```java
dropdown.deselectByIndex(1);
```

### E. deselectAll()

Deselects all selected options.

```java
dropdown.deselectAll();
```

**Note:** Deselect methods work only with multi-select dropdowns.

---

## 8. Standard Dropdown vs Custom Dropdown

| Standard Dropdown | Custom Dropdown |
|---|---|
| Uses HTML `<select>` | Often uses `div`, `li`, or `span` |
| Handled using Select class | Handled using normal Selenium methods |
| Supports Select methods | Select class does not work |

### Handling a Custom Dropdown

Custom dropdowns are handled using `click()` and locators.

Example:

```java
// Click the dropdown
driver.findElement(By.id("country")).click();

// Select India
driver.findElement(By.xpath("//li[text()='India']")).click();
```

**Important:** The locators above are illustrative. They must match the actual HTML of the application being tested.

---

## 9. Practical Example

Practice website:

https://the-internet.herokuapp.com/dropdown

Java code:

```java
import java.util.List;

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

            // Print all options
            List<WebElement> options = dropdown.getOptions();

            for (WebElement option : options) {
                System.out.println(option.getText());
            }

            // Check multiple selection
            System.out.println("Is Multiple: " + dropdown.isMultiple());

            // Print selected option
            System.out.println(
                    "Selected Option: " +
                    dropdown.getFirstSelectedOption().getText()
            );

        } finally {
            driver.quit();
        }
    }
}
```

---

## 10. Important Interview Questions

**Q1. What is the Select class in Selenium?**

The Select class is used to handle standard HTML dropdown elements.

**Q2. Which HTML element is supported by the Select class?**

The HTML `<select>` element.

**Q3. What is the difference between selectByVisibleText() and selectByValue()?**

VisibleText selects using displayed text, while Value selects using the HTML value attribute.

**Q4. What is the difference between getOptions() and getAllSelectedOptions()?**

`getOptions()` returns all available options, while `getAllSelectedOptions()` returns only selected options.

**Q5. How do you check whether a dropdown supports multiple selections?**

Using the `isMultiple()` method.

**Q6. Can we use the Select class for custom dropdowns?**

No. Custom dropdowns are handled using normal Selenium locators and methods.

**Q7. What is the difference between selectByIndex(0) and selectByIndex(1)?**

Index 0 selects the first option, while index 1 selects the second option.

**Q8. What is deselectAll()?**

It deselects all selected options in a multi-select dropdown.

---

## 11. Day 4 Practice Checklist

- [ ] Understand standard and custom dropdowns.
- [ ] Practice Select class.
- [ ] Use selectByVisibleText().
- [ ] Use selectByValue().
- [ ] Use selectByIndex().
- [ ] Practice getOptions().
- [ ] Practice getFirstSelectedOption().
- [ ] Understand isMultiple().
- [ ] Learn multi-select methods.
- [ ] Practice custom dropdown handling.
- [ ] Complete Java practical.
- [ ] Save notes to GitHub.

---

## 12. Key Takeaways

- Select class is used for standard HTML dropdowns.
- Select class works only with `<select>` elements.
- Custom dropdowns require normal Selenium locators.
- Indexing starts from 0.
- `isMultiple()` checks multiple-selection support.
- `getOptions()` retrieves all available options.
- Deselect methods are used with multi-select dropdowns.

**Day 4 Completed – Dropdown Handling in Selenium WebDriver.**