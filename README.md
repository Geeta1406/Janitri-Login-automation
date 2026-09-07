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

Janitri-Login-Automation
│
├── src
│   ├── main
│   │   └── java
│   │       ├── BasePage
│   │       │   ├── BaseTest.java
│   │       │   └── Screenshots.java
│   │       │
│   │       └── Pages
│   │           └── LoginPage.java
│   │
│   └── test
│       └── java
│           └── Test
│               └── LoginTest.java
│
├── Screenshots
├── pom.xml
├── testng.xml
└── README.md

