# Day 6 – Mouse and Keyboard Actions in Selenium WebDriver

## 1. What is the Actions Class?

The Actions class in Selenium is used to perform advanced mouse and keyboard interactions on web elements.

Examples:
- Mouse hover
- Double click
- Right click
- Drag and drop
- Keyboard shortcuts
- Click and hold

### Import Statement

```java
import org.openqa.selenium.interactions.Actions;
```

### Creating an Actions Object

```java
Actions actions = new Actions(driver);
```

The `perform()` method executes the action.

---

## 2. Mouse Hover – moveToElement()

Moves the mouse pointer over a specified element.

```java
WebElement image = driver.findElement(By.xpath("(//div[@class='figure'])[1]"));

actions.moveToElement(image).perform();
```

**Practice website:** https://the-internet.herokuapp.com/hovers

---

## 3. Double Click – doubleClick()

Performs a double-click on an element.

```java
WebElement button = driver.findElement(By.id("doubleClickBtn"));

actions.doubleClick(button).perform();
```

**Practice website:** https://demoqa.com/buttons

---

## 4. Right Click – contextClick()

Performs a right-click on an element.

```java
WebElement button = driver.findElement(By.id("rightClickBtn"));

actions.contextClick(button).perform();
```

---

## 5. Click and Hold – clickAndHold()

Presses and holds the mouse button on an element.

```java
WebElement element = driver.findElement(By.id("element"));

actions.clickAndHold(element).perform();
```

---

## 6. Release – release()

Releases the currently held mouse button.

```java
actions.release().perform();
```

---

## 7. Drag and Drop – dragAndDrop()

Moves an element from a source location to a target location.

```java
WebElement source = driver.findElement(By.id("column-a"));

WebElement target = driver.findElement(By.id("column-b"));

actions.dragAndDrop(source, target).perform();
```

**Practice website:** https://the-internet.herokuapp.com/drag_and_drop

### Alternative Drag and Drop Method

```java
actions.clickAndHold(source)
       .moveToElement(target)
       .release()
       .perform();
```

---

## 8. Keyboard Actions in Selenium

Keyboard actions are used to automate keyboard interactions such as Ctrl+A, Enter, Shift and Tab.

### Important Keyboard Methods

| Method / Key | Purpose |
|---|---|
| `sendKeys()` | Enters text or keyboard keys |
| `keyDown()` | Presses and holds a key |
| `keyUp()` | Releases a key |
| `Keys.CONTROL` | Ctrl key |
| `Keys.SHIFT` | Shift key |
| `Keys.ENTER` | Enter key |
| `Keys.TAB` | Tab key |
| `Keys.ESCAPE` | Escape key |

### A. Ctrl + A

Selects all text.

```java
actions.keyDown(Keys.CONTROL)
       .sendKeys("a")
       .keyUp(Keys.CONTROL)
       .perform();
```

### B. Enter Key

```java
input.sendKeys(Keys.ENTER);
```

### C. Shift + A

```java
actions.keyDown(Keys.SHIFT)
       .sendKeys("a")
       .keyUp(Keys.SHIFT)
       .perform();
```

### D. Tab Key

```java
input.sendKeys(Keys.TAB);
```

Required import:

```java
import org.openqa.selenium.Keys;
```

**Practice website:** https://the-internet.herokuapp.com/key_presses

---

## 9. Handling StaleElementReferenceException

### What is StaleElementReferenceException?

It occurs when Selenium tries to interact with an element that is no longer attached to the current DOM.

### Common Reasons

- Page refresh
- DOM updated dynamically
- Element removed and recreated
- Page content changed after an action

### How to Handle It?

Locate the element again:

```java
String resultText =
        driver.findElement(By.id("result")).getText();

System.out.println(resultText);
```

Alternatively, use Explicit Wait:

```java
WebDriverWait wait =
        new WebDriverWait(driver, Duration.ofSeconds(10));

WebElement result = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.id("result"))
);

System.out.println(result.getText());
```

Required imports:

```java
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
```

---

## 10. Important Interview Questions

**Q1. What is the Actions class in Selenium?**

Actions class is used to perform advanced mouse and keyboard interactions.

**Q2. What is moveToElement()?**

It moves the mouse pointer over a specified element.

**Q3. What is doubleClick()?**

It performs a double-click on an element.

**Q4. What is contextClick()?**

It performs a right-click on an element.

**Q5. What is dragAndDrop()?**

It drags an element from a source location and drops it onto a target.

**Q6. What is clickAndHold()?**

It presses and holds the mouse button on an element.

**Q7. What is perform()?**

It executes the action sequence created using the Actions class.

**Q8. Difference between keyDown() and keyUp()?**

keyDown() presses and holds a key, while keyUp() releases it.

**Q9. How do you perform Ctrl+A in Selenium?**

Using keyDown(Keys.CONTROL), sendKeys("a") and keyUp(Keys.CONTROL).

**Q10. What is StaleElementReferenceException?**

It occurs when Selenium tries to access an element that is no longer attached to the current DOM.

**Q11. How can you handle StaleElementReferenceException?**

Locate the element again or wait until the updated element becomes available.

---

## 11. Practice Websites

| Topic | Website |
|---|---|
| Mouse Hover | https://the-internet.herokuapp.com/hovers |
| Double Click | https://demoqa.com/buttons |
| Right Click | https://demoqa.com/buttons |
| Drag and Drop | https://the-internet.herokuapp.com/drag_and_drop |
| Keyboard Actions | https://the-internet.herokuapp.com/key_presses |

---

## 12. Day 6 Practice Checklist

- [ ] Understand Actions class.
- [ ] Practice moveToElement().
- [ ] Practice doubleClick().
- [ ] Practice contextClick().
- [ ] Practice clickAndHold().
- [ ] Practice release().
- [ ] Practice dragAndDrop().
- [ ] Practice keyDown() and keyUp().
- [ ] Practice Ctrl+A and Enter.
- [ ] Understand StaleElementReferenceException.
- [ ] Revise interview questions.
- [ ] Save Java code and notes to GitHub.

---

## 13. Key Takeaways

- Actions class handles advanced mouse and keyboard interactions.
- `perform()` executes the action.
- `moveToElement()` performs mouse hover.
- `doubleClick()` performs double-click.
- `contextClick()` performs right-click.
- `dragAndDrop()` moves an element from source to target.
- `keyDown()` and `keyUp()` handle keyboard key presses.
- StaleElementReferenceException can be handled by locating the element again or using explicit waits.

**Day 6 Completed – Mouse and Keyboard Actions in Selenium WebDriver.**