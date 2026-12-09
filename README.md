Wishlist to Cart Validation - QA Automation
============================================

Automated test project for Scenario 5 (Wishlist to Cart Validation) of the
Dyad Technologies QA Automation practical assessment.

Website under test: https://demowebshop.tricentis.com/


1. Scenario covered
-------------------
1. Register a new user with a unique email.
2. Search for products containing the keyword "Book".
3. Add 2 books to the Wishlist.
4. Move the products from the Wishlist to the Shopping Cart.
5. Update the quantity of one product to 2.
6. Verify the cart subtotal is calculated correctly.
7. Apply an invalid coupon code and verify the error message.
8. Log out.

Validation criteria automated as real assertions:
- User registration is successful.
- 2 products are present in the Wishlist.
- Products are present in the Cart.
- Cart subtotal matches the expected calculation.
- Invalid coupon shows an error message.
- User is logged out successfully.


2. Tech stack
-------------
- Java 17 or higher
- Maven
- Selenium WebDriver 4.27.0
- Cucumber (BDD) 7.20.1 with PicoContainer for dependency injection
- TestNG 7.10.2
- Page Object Model (POM)


3. Project structure
--------------------
src/test/java
  pages/            Page objects (BasePage, RegisterPage, SearchPage,
                    ProductDetailsPage, WishlistPage, CartPage, HeaderPage)
  stepdefinitions/  Cucumber step definitions and Hooks
  context/          TestContext - shares the driver and test data between steps
  models/           Product - holds name, unit price, quantity
  utils/            Config, DataUtil, DriverFactory, PriceUtil
  runners/          TestRunner (Cucumber + TestNG)
src/test/resources/features
                    Gherkin feature files
pom.xml             Dependencies and Maven configuration


4. Prerequisites
----------------
- JDK 17 or higher (java -version)
- Maven (mvn -version), or an IDE with Maven support such as Eclipse
- Google Chrome installed (Selenium Manager downloads the matching driver)
- Internet access


5. How to run
-------------
From the command line, in the project folder:

    mvn clean test

From Eclipse:

    Right click on the project > Run As > Maven test


6. Reports
----------
After a run, open the Cucumber HTML report:

    target/cucumber-report.html

A screenshot is attached to the report when a scenario fails.


7. Design notes
---------------
- Page Object Model: page interactions live in pages/, test logic lives in
  stepdefinitions/.
- No Thread.sleep(): explicit waits (WebDriverWait) are used in BasePage.
- Dynamic data: the unique email is generated at runtime, product names and
  prices are read from the site, and the expected subtotal is calculated in
  code from the price and quantity of the products in the cart.
- Each scenario gets its own browser through Hooks and its own TestContext.


8. Assumptions and known site behaviour
---------------------------------------
- Searching only for "Book" returns few results, so the search is refined to
  the Books category and also searches product descriptions.
- Not every book has an "Add to wishlist" button, so the test goes through the
  search results and adds the first 2 books that offer it.
- On the Wishlist page, selecting several products and clicking "Add to cart"
  moved only one product to the cart. The test therefore moves the wishlist
  products in one go, then adds one more book directly from its product page,
  and verifies that book is present in the cart.
- Quantity is updated for the first product in the cart.
- The invalid coupon code used is INVALID123.
- Only dummy test data is used. Password is defined in utils/Config.java.
