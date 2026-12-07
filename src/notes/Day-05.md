# Day 5 – Alerts, Frames and Windows in Selenium

## 1. JavaScript Alerts

Alerts are JavaScript popups displayed by web applications to show messages, request confirmation, or accept user input.

There are three types of JavaScript alerts:

1. Simple Alert
2. Confirmation Alert
3. Prompt Alert

### Switching to an Alert

```java
Alert alert = driver.switchTo().alert();
```

Import:

```java
import org.openqa.selenium.Alert;
```

### A. Simple Alert

Displays a message with an OK button.

```java
Alert alert = driver.switchTo().alert();

System.out.println(alert.getText());

alert.accept();
```

### B. Confirmation Alert

Displays OK and Cancel buttons.

```java
Alert alert = driver.switchTo().alert();

alert.accept();  // Click OK

// alert.dismiss(); // Click Cancel
```

### C. Prompt Alert

Allows the user to enter text.

```java
Alert alert = driver.switchTo().alert();

alert.sendKeys("Hello Selenium");

alert.accept();
```

### Important Alert Methods

| Method | Purpose |
|---|---|
| `switchTo().alert()` | Switches to the alert |
| `getText()` | Gets alert message |
| `accept()` | Clicks OK |
| `dismiss()` | Clicks Cancel |
| `sendKeys()` | Enters text into a prompt |

---

## 2. Frames and iFrames

An iFrame is an HTML element used to embed another HTML document inside the current webpage.

Examples:
- Embedded videos
- Payment forms
- Maps
- Embedded documents

### Switching to a Frame

**Using ID or Name:**

```java
driver.switchTo().frame("frameId");
```

**Using Index:**

```java
driver.switchTo().frame(0);
```

**Using WebElement:**

```java
WebElement frame = driver.findElement(By.id("frameId"));

driver.switchTo().frame(frame);
```

### Interacting with Elements Inside a Frame

```java
WebElement editor = driver.findElement(By.id("tinymce"));

editor.clear();

editor.sendKeys("Learning Selenium Frames");
```

### Switching Back to Main Page

```java
driver.switchTo().defaultContent();
```

### Switching to Parent Frame

```java
driver.switchTo().parentFrame();
```

### Difference Between defaultContent() and parentFrame()

- `defaultContent()` switches to the main webpage.
- `parentFrame()` switches to the immediate parent frame.

---

## 3. Handling Multiple Windows and Tabs

A browser window or tab has a unique Window Handle.

Selenium uses window handles to identify and switch between browser windows.

### Important Methods

| Method | Purpose |
|---|---|
| `getWindowHandle()` | Returns current window ID |
| `getWindowHandles()` | Returns IDs of all open windows |
| `switchTo().window()` | Switches to a specific window |
| `close()` | Closes current window |
| `quit()` | Closes all browser windows and ends session |

### Getting the Current Window ID

```java
String parentWindow = driver.getWindowHandle();

System.out.println(parentWindow);
```

### Getting All Window IDs

```java
Set<String> windows = driver.getWindowHandles();

System.out.println("Total Windows: " + windows.size());
```

### Switching to a Child Window

```java
String parentWindow = driver.getWindowHandle();

driver.findElement(By.linkText("Click Here")).click();

Set<String> windows = driver.getWindowHandles();

for (String window : windows) {

    if (!window.equals(parentWindow)) {

        driver.switchTo().window(window);

        System.out.println(driver.getTitle());
    }
}
```

### Switching Back to Parent Window

```java
driver.switchTo().window(parentWindow);
```

---

## 4. Practice Websites

| Topic | Practice Website |
|---|---|
| JavaScript Alerts | https://the-internet.herokuapp.com/javascript_alerts |
| Frames and iFrames | https://the-internet.herokuapp.com/iframe |
| Multiple Windows | https://the-internet.herokuapp.com/windows |

---

## 5. Important Interview Questions

**Q1. What is an alert in Selenium?**

An alert is a JavaScript popup used to display messages or request user interaction.

**Q2. What are the three types of JavaScript alerts?**

Simple Alert, Confirmation Alert and Prompt Alert.

**Q3. How do you handle alerts in Selenium?**

Using `driver.switchTo().alert()`.

**Q4. Difference between accept() and dismiss()?**

`accept()` clicks OK, whereas `dismiss()` clicks Cancel.

**Q5. What is an iFrame?**

An iFrame embeds another HTML document inside the current webpage.

**Q6. How do you switch to an iframe?**

Using `driver.switchTo().frame()`.

**Q7. How do you return to the main webpage?**

Using `driver.switchTo().defaultContent()`.

**Q8. Difference between parentFrame() and defaultContent()?**

`parentFrame()` switches to the immediate parent frame, while `defaultContent()` switches to the main webpage.

**Q9. What is a Window Handle?**

A Window Handle is a unique identifier assigned to a browser window.

**Q10. Difference between getWindowHandle() and getWindowHandles()?**

`getWindowHandle()` returns the current window ID, while `getWindowHandles()` returns all open window IDs.

**Q11. Difference between close() and quit()?**

`close()` closes the current window, while `quit()` closes all windows and ends the WebDriver session.

**Q12. Can Select class handle JavaScript alerts?**

No. Alerts are handled using the Alert interface.

---

## 6. Day 5 Practice Checklist

- [ ] Handle Simple Alert.
- [ ] Handle Confirmation Alert.
- [ ] Handle Prompt Alert.
- [ ] Practice getText(), accept() and dismiss().
- [ ] Enter text using sendKeys() in a prompt.
- [ ] Switch to an iframe.
- [ ] Interact with elements inside an iframe.
- [ ] Switch back using defaultContent().
- [ ] Handle multiple browser windows.
- [ ] Practice getWindowHandle() and getWindowHandles().
- [ ] Revise interview questions.
- [ ] Save notes and Java code to GitHub.

---

## 7. Key Takeaways

- JavaScript alerts are handled using the Alert interface.
- `accept()` clicks OK and `dismiss()` clicks Cancel.
- Frames require switching before accessing their elements.
- `defaultContent()` returns to the main webpage.
- Window Handles identify browser windows.
- `close()` closes one window; `quit()` ends the complete browser session.

**Day 5 Completed – Alerts, Frames and Windows in Selenium WebDriver.**