# 981241 - Automation Demo Project

This is a basic Playwright project, with https://the-internet.herokuapp.com/ as a base for demonstrating test automation.
For the full end-to-end test flow, refer to EndToEndTest.java.

The end-to-end test script flows as follows:
1. Login with valid username and password
2. Validate successful login
3. Log out of secure area
4. Validate successful logout
5. Navigate to another page with checkboxes
6. Uncheck all checkboxes on page
7. Validate all checkboxes are unchecked
8. Check all checkboxes on page
9. Validate all checkboxes are checked
10. Navigate to another page with a dynamic element
11. Load and validate dynamic element on page
12. Navigate to another different page with a dynamic element
13. Load and validate dynamic element on page

To run the end-to-end test, run the following Maven command within this directory:
```
mvn clean test -Dtest=EndToEndTest
```

The test suite also includes 
helper page objects, feature files, and individual test scripts
for each page used in the full end-to-end test script.
The step definition for the login feature is also
included to demonstrate the author's ability 
to implement BDD-compliant feature steps.