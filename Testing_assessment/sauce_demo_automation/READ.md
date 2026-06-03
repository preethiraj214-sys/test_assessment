Sauce_demo_automation project

## Project Overview
This project automates the Sauce Demo website using Selenium WebDriver in Java.

Website: https://www.saucedemo.com

---

## Tools Used
- Java
- Selenium WebDriver
- ChromeDriver

---

## Test Scenarios Covered

### Flow 1: Valid Login and Checkout
- Login using valid user (standard_user)
- Add two products to cart
- Open cart and verify items
- Proceed to checkout
- Enter user details
- Complete order
- Verify success message

Expected Result:
- "Thank you for your order!" message should be displayed

---

### Flow 2: Locked User Login
- Login using locked_out_user
- Verify error message is displayed

Expected Result:
- Locked user error message should be shown

---

## How to Run the Project

1. Open project in Eclipse / IntelliJ IDEA
2. Add Selenium JAR or Maven dependency
3. Run `CheckoutTest.java`
4. Run `LockedUserTest.java`

---


