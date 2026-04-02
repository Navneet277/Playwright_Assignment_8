# Playwright CI Assignment

## Objective

Integrate Playwright Java tests into CI pipelines,
run tests in headless mode, and use environment variables.

---

## Framework Design

This project follows structured test automation design:

- BaseTest (Test Setup)
- BrowserFactory (Browser Handling)
- EnvManager (Environment Variables)
- Test Classes

---

## Tools Used

- Java
- Maven
- Playwright
- TestNG
- GitHub Actions

---

## How to Run Locally

Install browsers:

mvn exec:java -e \
-Dexec.mainClass=com.microsoft.playwright.CLI \
-Dexec.args="install"

Run tests:

mvn test

---

## CI Pipeline

GitHub Actions automatically:

- Builds project
- Installs browsers
- Runs tests
- Uploads reports

---

## Environment Variables

Stored in `.env`

BASE_URL=https://playwright.dev  
HEADLESS=true  
BROWSER=chromium  
TIMEOUT=30000