# Day 8 – JavaScriptExecutor in Selenium

## 1. What is JavaScriptExecutor?
JavaScriptExecutor is an interface in Selenium WebDriver used to execute JavaScript code directly in the browser.

**Syntax:**
```java
JavascriptExecutor js = (JavascriptExecutor) driver;
```

## 2. executeScript()
Executes JavaScript synchronously.

```java
js.executeScript("return document.title;");
js.executeScript("return document.URL;");
```

## 3. Scrolling using JavaScriptExecutor

Scroll to bottom:
```java
js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
```

Scroll to top:
```java
js.executeScript("window.scrollTo(0, 0);");
```

Scroll by pixels:
```java
js.executeScript("window.scrollBy(0, 500);");
```

## 4. Scroll an element into view

```java
WebElement element = driver.findElement(By.id("large-table"));

js.executeScript("arguments[0].scrollIntoView(true);", element);
```

`arguments[0]` represents the first argument passed to the JavaScript code.

## 5. JavaScript Click

```java
js.executeScript("arguments[0].click();", element);
```

Prefer Selenium's normal `element.click()` whenever possible. JavaScript click is an alternative when required.

## 6. executeAsyncScript()

Executes asynchronous JavaScript. Selenium waits for the callback to return a result.

```java
driver.manage().timeouts()
      .scriptTimeout(Duration.ofSeconds(10));

Object result = js.executeAsyncScript(
    "var callback = arguments[arguments.length - 1];" +
    "setTimeout(function() {" +
    "callback('Completed');" +
    "}, 2000);"
);
```

## 7. Important Differences

| executeScript() | executeAsyncScript() |
|---|---|
| Synchronous execution | Asynchronous execution |
| Returns after script execution | Returns when callback is invoked |
| No callback required | Callback required |

## 8. Important Interview Points
- JavaScriptExecutor is an interface.
- WebDriver is typecast to JavascriptExecutor.
- `arguments[0]` refers to the first passed argument.
- `scrollIntoView()` scrolls until an element is visible.
- `scriptTimeout()` defines the maximum time Selenium waits for an asynchronous script.
- Prefer native Selenium interactions over JavaScript interactions when possible.