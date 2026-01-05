# Selenium Automation Testing with Java & JUnit 5

This repository contains an automated functional testing project for the **Guru99 Bank** login system. It leverages **Selenium WebDriver** and the **Data-Driven Testing (DDT)** methodology to ensure robust and maintainable test scripts.

## 🚀 Tech Stack & Core Technologies
* **Language:** Java 17
* **Testing Framework:** JUnit 5 (Jupiter)
* **Automation Tool:** Selenium WebDriver (v4.39.0)
* **Build Tool:** Maven
* **Key Techniques:**
    * **Data-Driven Testing (DDT):** Test data is decoupled from logic using `@ParameterizedTest` and `@MethodSource` to run the same test with multiple data sets.
    * **Locator Strategy:** Uses specialized **XPath** and **CSS Selectors** for precise web element identification.
    * **Synchronization:** Implements `Thread.sleep()` for handling page rendering transitions.

## 📂 Project Structure
```
.
├── src
│   ├── main/java         # Application logic (e.g., Selenium2Go.java)
│   └── test/java         # Test suites (e.g., Guru99Test.java)
├── pom.xml               # Maven configuration & dependency management
└── chromedriver.exe      # Executable driver for Chrome automation
```
### Detailed Components:
* `src/test/java/com/wangfong/selenium/guru99/`: Contains the core automation scripts, including `Guru99Test.java` which implements the login test logic.
* `chromedriver.exe`: A standalone executable used by Selenium WebDriver to control the Google Chrome browser.
* `pom.xml`: Defines the project's dependencies (Selenium 4, JUnit 5) and build configurations for generating executable JARs.
## 🛠 Setup & Execution
1.  **Prerequisites:** Ensure **JDK 17** and **Maven** are installed on your system.
2.  **Clone the Repository:**
    ```bash
    git clone [your-repository-url]
    ```
3.  **Run the Tests:**
    Execute the following command in the project root:
    ```bash
    mvn clean test
    ```

## 📝 Test Scenario: Login Validation
The current test suite automates the following steps:
1.  Navigate to the Guru99 Login Page.
2.  Input **Username** and **Password** retrieved from the `initData` provider.
3.  Click the **Login** button.
4.  **Verification:** Assert that the welcome message matches the expected format: `Manger Id : [username]`.

## ⚙️ Maven Build Configuration
The `pom.xml` is configured with essential plugins:
* **maven-surefire-plugin:** Automates the execution of JUnit tests during the test phase.
* **maven-assembly-plugin:** Packages the project into a "fat JAR" (including all dependencies) for easy distribution.
