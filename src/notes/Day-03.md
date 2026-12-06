
# Day 03 — Selenium WebElement Methods

## 1. What is WebElement?

WebElement is an interface in Selenium WebDriver that represents an individual HTML element on a webpage.

Examples:
- Textbox
- Button
- Checkbox
- Radio button
- Link
- Dropdown

Example:

```java
WebElement username = driver.findElement(By.id("username"));
```

## 2. WebElement Methods

### 2.1 sendKeys()

Used to enter text into an input field.

```java
driver.findElement(By.id("username"))
      .sendKeys("tomsmith");
```

### 2.2 click()

Used to click a button, link, checkbox or another clickable element.

```java
driver.findElement(By.className("radius")).click();
```

### 2.3 clear()

Used to remove existing text from an input field.

```java
driver.findElement(By.id("username")).clear();
```

### 2.4 getText()

Used to retrieve the visible text of an element.

```java
String heading = driver.findElement(By.tagName("h2")).getText();

System.out.println("Heading: " + heading);
```

### 2.5 getAttribute()

Used to retrieve the value of an HTML attribute.

```java
String type = driver.findElement(By.id("username"))
                    .getAttribute("type");

System.out.println("Input type: " + type);
```

### 2.6 isDisplayed()

Checks whether an element is visible on the webpage.

```java
boolean visible = driver.findElement(By.id("username"))
                        .isDisplayed();

System.out.println("Visible: " + visible);
```

### 2.7 isEnabled()

Checks whether an element is enabled and available for interaction.

```java
boolean enabled = driver.findElement(By.id("username"))
                        .isEnabled();

System.out.println("Enabled: " + enabled);
```

### 2.8 isSelected()

Checks whether a checkbox, radio button or selectable option is selected.

```java
boolean selected = driver.findElement(
        By.xpath("(//input[@type='checkbox'])[1]")
).isSelected();

System.out.println("Selected: " + selected);
```

## 3. WebDriver vs WebElement

| WebDriver | WebElement |
|---|---|
| Controls the browser | Represents an individual HTML element |
| Opens webpages | Interacts with elements |
| Uses get() | Uses click() |
| Uses quit() | Uses sendKeys() |
| Browser-level interface | Element-level interface |

Example:

```java
WebDriver driver = new ChromeDriver();

WebElement username = driver.findElement(By.id("username"));
```

## 4. findElement() vs findElements()

### findElement()

- Returns the first matching WebElement.
- Throws NoSuchElementException if no matching element is found.

```java
WebElement username = driver.findElement(By.id("username"));
```

### findElements()

- Returns a list of matching WebElements.
- Returns an empty list if no matching elements are found.

```java
List<WebElement> links = driver.findElements(By.tagName("a"));

System.out.println("Total links: " + links.size());
```

## 5. Practical Websites

### Login Automation

Website:

https://the-internet.herokuapp.com/login

Credentials:

- Username: tomsmith
- Password: SuperSecretPassword!

Methods practised:

- sendKeys()
- clear()
- click()
- getText()
- getAttribute()
- isDisplayed()
- isEnabled()

### Checkbox Automation

Website:

https://the-internet.herokuapp.com/checkboxes

Methods practised:

- isSelected()
- click()

## 6. Common Selenium Exception

### NoSuchElementException

Occurs when Selenium cannot locate the requested element.

Possible reasons:

1. Incorrect locator.
2. Wrong XPath or CSS Selector.
3. Element not loaded.
4. Wrong page URL.
5. Element inside an iframe.

Debugging approach:

1. Inspect the element in browser DevTools.
2. Verify the locator.
3. Check the current URL.
4. Check whether the element has loaded.
5. Check whether the element is inside an iframe.

## 7. WebDriver Browser Closing Methods

### close()

Closes the current browser window.

```java
driver.close();
```

### quit()

Closes all browser windows opened by the WebDriver session and ends the session.

```java
driver.quit();
```

## 8. Interview Questions

1. What is WebElement in Selenium?
2. What is the purpose of sendKeys()?
3. What is the difference between click() and sendKeys()?
4. What is the purpose of clear()?
5. What is the difference between getText() and getAttribute()?
6. What is the difference between isDisplayed() and isEnabled()?
7. What is isSelected()?
8. What is the difference between WebDriver and WebElement?
9. What is the difference between findElement() and findElements()?
10. What is NoSuchElementException?
11. What is the difference between close() and quit()?
12. What is the return type of isDisplayed()?
13. What is the return type of isEnabled()?
14. What is the return type of isSelected()?

## 9. What I Learned

- Understanding WebElement in Selenium.
- Entering text using sendKeys().
- Clicking elements using click().
- Clearing input fields using clear().
- Reading visible text using getText().
- Retrieving HTML attributes using getAttribute().
- Checking visibility using isDisplayed().
- Checking enabled status using isEnabled().
- Checking selection status using isSelected().
- Understanding WebDriver and WebElement.
- Understanding findElement() and findElements().
- Handling NoSuchElementException.

## 10. Day 03 Summary

Topic: Selenium WebElement Methods

Programming Language: Java

Automation Tool: Selenium WebDriver

Build Tool: Maven

IDE: IntelliJ IDEA

Browser: Google Chrome

GitHub Repository:

https://github.com/AayushiJaiswal/selenium-java-automation-journey
