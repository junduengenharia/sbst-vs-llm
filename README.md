# SBST vs LLM — Automated Test Generation (Java)
# Academic project developed for the Software Testing discipline.

GitHub Repository:
https://github.com/junduengenharia/sbst-vs-llm

This project presents a controlled academic experiment comparing different strategies for automated software test generation.


---


## 🎯 Objective


Evaluate the effectiveness, maintainability, and practical usability of three testing approaches:


- **Baseline** — manually written tests  
- **LLM-assisted** — tests generated with support from Large Language Models  
- **SBST** — Search-Based Software Testing using EvoSuite  


The same target class (`Calculator`) was used to ensure a fair comparison.


---


## 🧪 Project Structure



src/test/java/com/valelanche/demo/

├── baseline → manually written tests
├── llm → tests generated with LLM assistance
└── evosuite → automatically generated tests (SBST)



---


## ⚙️ Technologies


- Java 17  
- Maven  
- JUnit 5  
- JaCoCo (code coverage)  
- PIT (mutation testing)  
- EvoSuite  


---


## ▶️ Running the Tests


```bash
mvn clean test

Coverage report:

target/site/jacoco/index.html
📊 Metrics Summary
Strategy	Tests	Coverage	Readability	Maintainability
Baseline	✔	High	High	High
LLM	✔	High	Very High	Very High
EvoSuite	✔	Very High	Low	Low
✅ Execution Result

Tests run: 26
Failures: 0
Errors: 0
Skipped: 0