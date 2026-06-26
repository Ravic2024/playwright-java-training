# Playwright Java Training — Modules 2 and 3

A Maven + TestNG + Playwright Java project for hands-on training against:

`https://the-internet.herokuapp.com`

All framework and test Java files are under `src/test/java` only.

## Coverage

### Module 2 — Playwright fundamentals

- `Playwright → Browser → BrowserContext → Page` lifecycle
- ThreadLocal Playwright stack for TestNG parallel classes
- New isolated BrowserContext and Page for every test method
- Locator techniques: text, role, CSS, XPath, filter, first, last, nth, count
- Auto-waiting and dynamic elements without `Thread.sleep()`
- Playwright web-first assertions
- Page, console, request-failure and page-error listeners

### Module 3 — Web elements and interactions

- Checkboxes
- Dropdowns
- Number input and keyboard operations
- Add/remove dynamic elements
- Asynchronous enable/disable and remove/add controls
- File upload
- Sortable WebTable: rows, columns, headers, cells, matching row and column values
- WYSIWYG iframe
- Nested frames
- Open Shadow DOM
- Alert, confirm and prompt dialogs
- New windows/popups
- Hover
- Right-click/context menu
- Keyboard events
- Slider
- Drag and drop
- File download

### Reporting and debugging

- Allure TestNG integration
- Allure steps, epic, feature, story and severity metadata
- Failure screenshots attached to Allure
- Failure traces attached to Allure
- Playwright trace ZIP generated under `target/traces`

## Project structure

```text
src/test/
├── java/com/company/training/
│   ├── base/
│   ├── factory/
│   ├── listeners/
│   ├── pages/
│   ├── tests/
│   └── utils/
└── resources/
    ├── config/config.properties
    ├── files/sample-upload.txt
    └── allure.properties
```

## Prerequisites

- JDK 21
- Maven 3.9+
- IntelliJ IDEA

Verify:

```bash
java -version
javac -version
mvn -version
```

All should use Java 21.

## Install Playwright browsers

```bash
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

## Run tests

```bash
mvn clean test
```

Headless:

```bash
mvn clean test -Dheadless=true
```

Firefox:

```bash
mvn clean test -Dbrowser=firefox -Dheadless=true
```

WebKit:

```bash
mvn clean test -Dbrowser=webkit -Dheadless=true
```

## Open Allure report

Using the included Maven plugin:

```bash
mvn allure:serve
```

Or with an installed Allure CLI:

```bash
allure serve target/allure-results
```

## Open a Playwright trace

Choose a ZIP from `target/traces`:

```bash
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="show-trace target/traces/<trace-file>.zip"
```

## Training order

1. Run `Module2FundamentalsTest` first.
2. Run `Module3ElementsTest` next.
3. Run `Module3AdvancedTest` last.
4. Intentionally change one assertion and rerun to demonstrate failure screenshots, Allure and Trace Viewer.

## Notes

- The public practice site occasionally changes or contains intentionally unusual implementations. A particular demo can therefore behave differently across browsers.
- `parallel="classes"` is used because each TestNG class owns one thread-local Playwright and Browser, while every test method receives a fresh BrowserContext and Page.
- Avoid changing the suite to `parallel="methods"` without also changing the lifecycle design.
