
# 🧮 JSC – Java Scientific Calculator

A modern scientific calculator built with **Spring Boot**, **Spring MVC**, **JSP**, and **Java**. JSC provides a clean web interface for performing basic arithmetic as well as advanced mathematical operations inspired by scientific calculators.

## ✨ Features

### Basic Operations

* ➕ Addition
* ➖ Subtraction
* ✖️ Multiplication
* ➗ Division
* 📊 Modulus

### Scientific Operations

* 🔢 Power (`xʸ`)
* ⬜ Square (`x²`)
* 🧊 Cube (`x³`)
* √ Square Root
* ∛ Cube Root
* 📈 Natural Log (`ln`)
* 📉 Base-10 Log (`log₁₀`)
* ⚡ Exponential (`eˣ`)

### Trigonometric Functions

* `sin(x)`
* `cos(x)`
* `tan(x)`

### Utility Functions

* Absolute Value
* Ceiling
* Floor
* Round
* Maximum
* Minimum
* Reciprocal (`1/x`)
* Factorial (`n!`)
* Random Number Generation

### Mathematical Constants

* π (Pi)
* Euler's Number (`e`)

---

## 🛠️ Tech Stack

* Java
* Spring Boot
* Spring MVC
* JSP (JavaServer Pages)
* Embedded Apache Tomcat
* HTML5
* CSS3

---

## 📁 Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── controller/
│   │       └── CalculatorController.java
│   ├── resources/
│   │   ├── static/
│   │   │   └── css/
│   │   │       └── style.css
│   │   └── application.properties
│   └── webapp/
│       └── views/
│           ├── index.jsp
│           └── result.jsp
```

---

## 🚀 Getting Started

### Prerequisites

* Java 17 or later
* Maven
* IntelliJ IDEA, Eclipse, or another Java IDE

### Clone the Repository

```bash
git clone https://github.com/<your-username>/JSC.git
cd JSC
```

### Run the Application

```bash
mvn spring-boot:run
```

Or run the Spring Boot main class directly from your IDE.

Open your browser and navigate to:

```text
http://localhost:8080/
```

---

## ⚙️ Configuration

Example `application.properties`:

```properties
spring.mvc.view.prefix=/views/
spring.mvc.view.suffix=.jsp
```

If port `8080` is unavailable:

```properties
server.port=8081
```

---

## 🎯 Learning Objectives

This project demonstrates:

* Spring MVC architecture
* Controller-based request handling
* JSP view rendering
* Model and ModelAndView usage
* Form submission and parameter binding
* Mathematical computations using Java's `Math` API
* Clean separation between controller, view, and static resources

---

## 🔮 Future Enhancements

* Calculation history
* Dark mode
* Keyboard shortcuts
* Memory functions (`M+`, `M-`, `MR`, `MC`)
* Expression parser with parentheses support
* Responsive mobile interface
* Theme customization

---

## 🤝 Contributing

Contributions, feature requests, and bug reports are welcome. Feel free to fork the repository and submit a pull request.

---

## 📄 License

This project is available under the MIT License. You are free to use, modify, and distribute it with appropriate attribution.

---

## 👨‍💻 Author

**Siva Rama Krishna**

Built as a hands-on project to explore Spring Boot, Spring MVC, JSP, and Java-based scientific calculations.
