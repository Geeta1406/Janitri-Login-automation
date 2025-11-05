# 🧪 Janitri Login Page Automation

This project automates the **Login functionality** of the **Janitri Web Application** using **Selenium WebDriver, Java, TestNG, Maven, and Page Object Model (POM)**.  
It is part of the **Janitri QA Internship Assignment**.

---

## 📌 Project Overview

The goal of this project is to validate the login workflow of the Janitri platform including:

- Field behavior and UI validation
- Password mask toggle behavior
- Valid and invalid login attempts
- Error message validation

Automation follows **Page Object Model** to maintain clean and scalable code.

---

## 🛠 Tech Stack & Tools Used

| Tool/Library | Purpose |
|-------------|---------|
| **Java** | Programming language |
| **Selenium WebDriver** | Browser automation |
| **TestNG** | Test execution & reporting |
| **Maven** | Build & dependency management |
| **Page Object Model (POM)** | Framework design pattern |
| **Apache Commons IO** | File & screenshot handling |
| **Extent Report (optional)** | HTML test reports |
| **GitHub** | Version control |

---

## 📂 Project Structure

Janitri-Login-Automation
│
├── src/main/java
│ ├── BasePage
│ │ ├── BaseTest.java # WebDriver Setup & teardown
│ │ └── Screenshots.java # Utility to take screenshots
│ ├── Pages
│ └── LoginPage.java # Page Object for Login Page
│
├── src/test/java
│ └── Test
│ └── LoginTest.java # Test cases for Login Page
│
├── Screenshots/ # Screenshots captured during tests
├── pom.xml # Maven dependencies
└── testng.xml # TestNG test suite

