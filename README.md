# E-Commerce Website - Sprint 2 (Java + TestNG)

**Student:** Kundan Mishra
**AF Code:** AF05376488

## About the Project
Core modules of an e-commerce website implemented in Java and tested with
TestNG (automated testing) and manual test cases.

## Modules
- Registration
- Login
- Products
- Payment
- Logout

## Technology Stack
- Java
- Maven
- TestNG
- Manual Testing

## OOP Concepts Used
| Concept | Where |
|---|---|
| Encapsulation | `User`, `Product` (private fields + getters) |
| Inheritance | `UpiPayment` and `CardPayment` extend `Payment`; test classes extend `BaseTest` |
| Polymorphism | `pay()` method is overridden in child classes |
| Abstraction | `UserService` and `ProductService` hide the internal logic |

## Project Structure
```
src/main/java/com/ecommerce/
    User.java, Product.java
    UserService.java, ProductService.java
    Payment.java, UpiPayment.java, CardPayment.java
src/test/java/com/ecommerce/
    BaseTest.java
    RegistrationTest.java, LoginTest.java
    ProductTest.java, LogoutTest.java
testng.xml
pom.xml
```

## Automated Tests (TestNG)
16 test methods in 4 test classes:

| Class | Tests |
|---|---|
| RegistrationTest | 5 |
| LoginTest | 4 |
| ProductTest | 4 |
| LogoutTest | 3 |

TestNG annotations used: `@BeforeClass`, `@BeforeMethod`, `@Test`,
`@AfterMethod`, `@AfterClass`.
Every test runs on fresh objects created in `@BeforeMethod`, so tests are
independent of each other.

## How to Run
1. Clone the repository
2. Open it as a Maven project in Eclipse or IntelliJ
3. Run from the command line:
```
mvn test
```
or right-click `testng.xml` and choose **Run As > TestNG Suite**.
