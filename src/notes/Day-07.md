# Day 7 – Waits in Selenium WebDriver

## 1. What are Waits in Selenium?

Waits in Selenium are used to handle synchronization between the automation script and the web application.

Sometimes web elements take time to load because of:
- Slow internet connection
- Server response time
- Dynamic webpage loading
- JavaScript execution
- AJAX requests

Waits help Selenium execute actions at the correct time instead of interacting with elements before they are ready.

### Types of Waits

There are three main types of waits:

1. Implicit Wait
2. Explicit Wait
3. Fluent Wait

---

## 2. Implicit Wait

### What is Implicit Wait?

Implicit Wait tells WebDriver to wait for a specified amount of time while locating an element.

It applies globally to element-location commands for that WebDriver session.

### Syntax

```java
driver.manage().timeouts()
      .implicitlyWait(Duration.ofSeconds(10));
```

### Example

```java
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWaitExample {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            driver.manage().timeouts()
                  .implicitlyWait(Duration.ofSeconds(10));

            driver.get("https://the-internet.herokuapp.com/login");

            WebElement username =
                    driver.findElement(By.id("username"));

            username.sendKeys("tomsmith");

        } finally {
            driver.quit();
        }
    }
}
```

### Important Points

- Implicit Wait applies globally to element location.
- It waits up to the specified timeout.
- If the element appears earlier, execution continues immediately.
- It does not guarantee that an element is visible or clickable.

---

## 3. Explicit Wait

### What is Explicit Wait?

Explicit Wait waits for a specific condition to become true before proceeding with the next step.

It is useful for dynamic web elements.

### Required Imports

```java
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
```

### Creating WebDriverWait Object

```java
WebDriverWait wait = new WebDriverWait(
        driver, Duration.ofSeconds(10)
);
```

### Important ExpectedConditions Methods

| Method | Purpose |
|---|---|
| `visibilityOfElementLocated()` | Waits until element becomes visible |
| `elementToBeClickable()` | Waits until element becomes clickable |
| `presenceOfElementLocated()` | Waits until element is present in DOM |
| `invisibilityOfElementLocated()` | Waits until element becomes invisible |
| `titleContains()` | Waits until page title contains specified text |
| `alertIsPresent()` | Waits until an alert appears |

### Example: Visibility of Element

Practice website:

https://the-internet.herokuapp.com/dynamic_loading/1

```java
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ExplicitWaitExample {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(10));

            driver.findElement(By.cssSelector("#start button")).click();

            WebElement result = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("finish")
                    )
            );

            System.out.println("Result: " + result.getText());

        } finally {
            driver.quit();
        }
    }
}
```

### Expected Output

```text
Result: Hello World!
```

### Important Points

- Explicit Wait is used for a specific condition.
- It waits until the condition becomes true.
- It stops waiting when the condition succeeds.
- If the condition is not satisfied within the timeout, it throws TimeoutException.

---

## 4. Fluent Wait

### What is Fluent Wait?

Fluent Wait is a type of wait that allows customization of:
- Maximum timeout
- Polling interval
- Exceptions to ignore

It is useful when elements load dynamically and require custom polling.

### Required Imports

```java
import java.time.Duration;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.FluentWait;
```

### Important Methods

| Method | Purpose |
|---|---|
| `withTimeout()` | Sets maximum waiting time |
| `pollingEvery()` | Sets interval between condition checks |
| `ignoring()` | Specifies exceptions to ignore |

### Example

```java
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.ChromeDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.FluentWait;

public class FluentWaitExample {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

            driver.findElement(By.cssSelector("#start button")).click();

            FluentWait<WebDriver> wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(20))
                    .pollingEvery(Duration.ofSeconds(2))
                    .ignoring(NoSuchElementException.class);

            WebElement result = wait.until(d -> {

                WebElement element =
                        d.findElement(By.id("finish"));

                return element.isDisplayed() ? element : null;
            });

            System.out.println("Result: " + result.getText());

        } finally {
            driver.quit();
        }
    }
}
```

### Explanation

- `withTimeout(20 seconds)` – Maximum waiting time is 20 seconds.
- `pollingEvery(2 seconds)` – Checks the condition every 2 seconds.
- `ignoring(NoSuchElementException.class)` – Ignores NoSuchElementException during polling.
- `wait.until()` – Keeps checking until the condition is satisfied or timeout occurs.

---

## 5. Difference Between Implicit, Explicit and Fluent Wait

| Feature | Implicit Wait | Explicit Wait | Fluent Wait |
|---|---|---|---|
| Scope | Global element location | Specific condition | Specific condition |
| Timeout | Configurable | Configurable | Configurable |
| Polling interval | Managed by WebDriver | Configurable | Configurable |
| Custom exception handling | No custom configuration | Possible | Configurable |
| Main use | Element location | Specific conditions | Custom polling and exception handling |

### Which Wait Should We Use?

- Implicit Wait: For a general element-location timeout.
- Explicit Wait: For specific conditions such as visibility or clickability.
- Fluent Wait: When custom polling intervals and ignored exceptions are needed.

**Important:** Avoid mixing implicit and explicit waits unnecessarily because it can produce unpredictable waiting times.

---

## 6. Important Selenium Exceptions Related to Waits

### A. TimeoutException

Occurs when the expected condition is not satisfied within the specified timeout.

### B. NoSuchElementException

Occurs when Selenium cannot locate an element.

### C. StaleElementReferenceException

Occurs when Selenium tries to access an element that is no longer attached to the current DOM.

### D. ElementNotInteractableException

Occurs when Selenium finds an element but cannot interact with it.

---

## 7. Important Interview Questions

**Q1. What are waits in Selenium?**

Waits are used to handle synchronization between automation scripts and web applications.

**Q2. What are the three types of waits in Selenium?**

Implicit Wait, Explicit Wait and Fluent Wait.

**Q3. What is Implicit Wait?**

Implicit Wait tells WebDriver to wait for a specified duration while locating elements.

**Q4. What is Explicit Wait?**

Explicit Wait waits for a specific condition to become true before proceeding.

**Q5. What is Fluent Wait?**

Fluent Wait allows customization of timeout, polling interval and ignored exceptions.

**Q6. What is polling interval?**

Polling interval is the time between successive checks of a condition.

**Q7. What is ExpectedConditions?**

ExpectedConditions is a Selenium utility class that provides predefined conditions such as visibility, clickability and presence of elements.

**Q8. Which wait is preferred for dynamic elements?**

Explicit Wait is generally preferred for dynamic elements because it waits for specific conditions.

**Q9. What is TimeoutException?**

It occurs when an expected condition is not satisfied within the specified waiting time.

**Q10. Can we use Implicit and Explicit Wait together?**

Technically yes, but it is not recommended to mix them unnecessarily because it can cause unpredictable waiting times.

**Q11. What is the difference between presence and visibility?**

Presence means the element exists in the DOM. Visibility means the element exists and is displayed on the page.

**Q12. What is elementToBeClickable()?**

It waits until an element is visible and enabled so that it can be clicked.

---

## 8. Practice Website

| Topic | Practice Website |
|---|---|
| Implicit Wait | https://the-internet.herokuapp.com/login |
| Explicit Wait | https://the-internet.herokuapp.com/dynamic_loading/1 |
| Fluent Wait | https://the-internet.herokuapp.com/dynamic_loading/1 |

---

## 9. Day 7 Practice Checklist

- [ ] Understand synchronization in Selenium.
- [ ] Learn Implicit Wait.
- [ ] Practice implicitlyWait().
- [ ] Learn Explicit Wait.
- [ ] Practice WebDriverWait.
- [ ] Understand ExpectedConditions.
- [ ] Practice visibilityOfElementLocated().
- [ ] Practice elementToBeClickable().
- [ ] Learn Fluent Wait.
- [ ] Practice withTimeout().
- [ ] Practice pollingEvery().
- [ ] Practice ignoring().
- [ ] Understand TimeoutException.
- [ ] Revise interview questions.
- [ ] Save Java code and notes to GitHub.

---

## 10. Key Takeaways

- Waits help Selenium synchronize with web applications.
- Implicit Wait applies globally to element location.
- Explicit Wait waits for a specific condition.
- Fluent Wait supports custom polling and exception handling.
- ExpectedConditions provides predefined waiting conditions.
- TimeoutException occurs when a condition is not met within the timeout.
- Explicit Wait is generally useful for dynamic web elements.

**Day 7 Completed – Waits in Selenium WebDriver.**