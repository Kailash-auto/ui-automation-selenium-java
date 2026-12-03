# UI Automation — Selenium, TestNG & Cucumber

[![Run Tests and Publish Allure Report](https://github.com/Kailash-auto/ui-automation-selenium-java/actions/workflows/allure-report.yml/badge.svg)](https://github.com/Kailash-auto/ui-automation-selenium-java/actions/workflows/allure-report.yml)
[![Latest Allure Report](https://img.shields.io/badge/Allure%20Report-Live-brightgreen)](https://kailash-auto.github.io/ui-automation-selenium-java/latest/)

> **📊 Latest Allure Report:** [https://kailash-auto.github.io/ui-automation-selenium-java/latest/](https://kailash-auto.github.io/ui-automation-selenium-java/latest/)

Automated UI test suite built with **Java 21**, **Maven**, **Selenium 4**, **TestNG**, and **Cucumber**, with CI/CD execution on GitHub Actions (`ubuntu-latest`) and live Allure reporting hosted on GitHub Pages.

## Tech Stack

- **Language & Build:** Java 21, Maven
- **UI & Test Frameworks:** Selenium 4, TestNG, Cucumber
- **Reporting:** Allure CLI (`2.46.2`) + GitHub Pages (`gh-pages` branch, `/latest/`)
- **CI/CD:** GitHub Actions (`ubuntu-latest` with headless browser execution)

## Running Tests Locally

Run tests in headless mode:

```bash
mvn clean test -Dheadless=true