🧪 UI Test Automation Framework (Selenium + Cucumber)
📌 Overview

This project is a UI Test Automation Framework designed to automate end-to-end scenarios for a sample e-commerce website (Flipkart).
It follows BDD (Behavior-Driven Development) principles using Cucumber and is built for scalability, reusability, and maintainability.

The framework integrates modern test automation best practices such as:

Selenium WebDriver for browser automation

Page Object Model (POM) for clean separation of test logic & UI elements

Cucumber (BDD) for readable Gherkin scenarios

Extent Reports for step-wise execution reporting with screenshots

Parallel Execution support for faster runs

Maven for build & dependency management

⚙️ Tech Stack

Language: Java

Test Framework: Cucumber (BDD)

Automation Library: Selenium WebDriver

Build Tool: Maven

Reports: Extent Reports

Design Pattern: Page Object Model (POM)

Execution: Parallel using TestNG & Cucumber options

📂 Project Structure
UIAutomationProject/
│── src/test/java/
│   ├── features/          # Gherkin feature files
│   ├── stepdefinitions/   # Step Definitions for feature files
│   ├── pages/             # Page Object Model classes
│   ├── hooks/             # Cucumber hooks (Before/After)
│   ├── runners/           # Cucumber Test Runners
│   ├── utils/             # Utilities (browser, waits, config, reusable methods)
│
│── src/test/resources/
│   ├── config.properties  # Environment configurations
│
│── reports/               # Execution reports (Extent + Screenshots)
│── pom.xml                # Maven dependencies
│── README.md              # Project documentation

🚀 How to Run
1️⃣ Clone the repo
git clone https://github.com/<your-username>/<repo-name>.git

2️⃣ Install dependencies
mvn clean install

3️⃣ Run tests (via Maven)
mvn test

4️⃣ Run tests (via Test Runner)

Open TestRunner.java inside runners package

Execute it directly (IDE or command line)

📊 Reporting

After execution, Extent Reports are generated inside the reports/ folder.

Reports include:

Step-wise test execution logs

Screenshots on failure

Pass/Fail status with timestamps

🔮 Next Enhancements

CI/CD integration with Jenkins

Cross-browser & cross-platform support (Grid / Docker / Cloud)

Tag-based selective execution

🤝 Contributing

Contributions, issues, and feature requests are welcome!
Feel free to fork this repo and raise a PR.
