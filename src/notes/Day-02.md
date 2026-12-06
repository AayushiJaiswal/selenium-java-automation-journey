
# Day 02 — Selenium Locators

## 1. What are Locators?

Locators are used by Selenium WebDriver to identify web elements on a webpage, such as input fields, buttons, links, headings, checkboxes and more.

## 2. Types of Selenium Locators

### 2.1 ID

Finds an element using its HTML id attribute.

Example:

```java
driver.findElement(By.id("username"));
```

### 2.2 Name

Finds an element using its name attribute.

Example:

```java
driver.findElement(By.name("username"));
```

### 2.3 Class Name

Finds an element using its class attribute. By.className() accepts one class name at a time.

Example:

```java
driver.findElement(By.className("radius"));
```

### 2.4 Link Text

Finds a link using its complete visible text.

Example:

```java
driver.findElement(By.linkText("Form Authentication"));
```

### 2.5 Partial Link Text

Finds a link using a part of its visible text.

Example:

```java
driver.findElement(By.partialLinkText("Form"));
```

### 2.6 Tag Name

Finds an element using its HTML tag name.

Example:

```java
driver.findElement(By.tagName("h2"));
```

### 2.7 CSS Selector

CSS Selector identifies elements using CSS-style patterns.

Common CSS Selector examples:

```css
#username
.radius
h2
input[name='username']
button[type='submit']
button.radius
input#username
input[type='password'][name='password']
#login button
```

Java example:

```java
driver.findElement(By.cssSelector("input#username"));
```

### 2.8 XPath

XPath is used to locate elements using HTML attributes, text and relationships.

**XPath using an attribute:**

```xpath
//input[@id='username']
```

**XPath using multiple conditions:**

```xpath
//input[@id='username' and @name='username']
```

**XPath using text:**

```xpath
//button[text()='Login']
```

**XPath using contains():**

```xpath
//button[contains(@class,'radius')]
```

**XPath using partial text:**

```xpath
//a[contains(text(),'Form')]
```

**XPath using starts-with():**

```xpath
//input[starts-with(@id,'user_login')]
```

## 3. XPath Relationships

XPath can also locate elements based on their relationship with other HTML elements.

### 3.1 Direct Child

```xpath
//div[@id='login']/form/input
```

### 3.2 Parent

```xpath
//input[@id='username']/..
```

### 3.3 Following Sibling

```xpath
//input[@id='username']/following-sibling::input
```

### 3.4 Preceding Sibling

```xpath
//button/preceding-sibling::input
```

### Difference between / and //

- `/` represents a direct child relationship.
- `//` represents a descendant at any depth.

## 4. Absolute XPath vs Relative XPath

### Absolute XPath

- Starts from the root of the HTML document.
- Follows the complete hierarchy of elements.
- Can break easily when the page structure changes.

### Relative XPath

- Starts from a selected element.
- Uses attributes, text or relationships.
- Usually more flexible and maintainable.

Example:

```xpath
//input[@id='username']
```

Relative XPath is generally preferred in Selenium automation.

## 5. Common Selenium Exception

### NoSuchElementException

This exception occurs when Selenium cannot locate the requested web element.

Possible reasons:

1. Incorrect locator.
2. Wrong HTML tag.
3. Element has not loaded yet.
4. Element is inside an iframe.
5. Element does not exist on the current page.

**Debugging approach:**

1. Inspect the element using browser DevTools.
2. Verify its HTML tag and attributes.
3. Check whether the locator is correct.
4. Verify whether the element has loaded.
5. Check whether the element is inside an iframe.

## 6. Practical Implementation

**Practice website:**

https://the-internet.herokuapp.com/

**Practice page:** Form Authentication

**Test credentials:**

- Username: tomsmith
- Password: SuperSecretPassword!

**Tasks performed:**

1. Opened the practice website.
2. Located the Form Authentication link.
3. Entered username and password.
4. Located and clicked the Login button.
5. Practised different locator strategies.
6. Retrieved the page heading using getText().

## 7. What I Learned

- How Selenium locators identify web elements.
- How to use ID, Name and Class Name.
- How to locate links using Link Text and Partial Link Text.
- How to use Tag Name.
- How to write CSS Selectors.
- How to create relative XPath expressions.
- How to use XPath contains() and starts-with().
- How to locate elements using XPath relationships.
- How to understand and debug NoSuchElementException.
- Why relative XPath is generally preferred over absolute XPath.

## 8. Interview Questions

1. What is a locator in Selenium?
2. How many locator strategies does Selenium WebDriver support?
3. What is the difference between ID and Name?
4. What is the difference between CSS Selector and XPath?
5. What is the difference between absolute XPath and relative XPath?
6. What is the difference between `/` and `//` in XPath?
7. What is XPath contains()?
8. What is XPath starts-with()?
9. What is NoSuchElementException?
10. Why does By.className() not accept multiple space-separated class names?

## 9. Day 02 Summary

**Topic:** Selenium Locators

**Language:** Java

**Tool:** IntelliJ IDEA

**Build Tool:** Maven

**Automation Tool:** Selenium WebDriver

**Practice Website:** The Internet Herokuapp

**GitHub Repository:**

https://github.com/AayushiJaiswal/selenium-java-automation-journey
