Feature: nopcommerce login
@sanity
Scenario: Successfull login with valid credentials 
Given Launch the browser
When user navigates to login page using url "https://admin-demo.nopcommerce.com/login"
And user enters email as "admin@yourstore.com" and password as "admin"
And click on login
Then page title should be "Dashboard / nopCommerce administration"
When user click on logout
Then page title should be "nopCommerce demo store. Login"
And close browser

Scenario Outline: Login Data Driven 
Given Launch the browser
When user navigates to login page using url "https://admin-demo.nopcommerce.com/login"
And user enters email as "<email>" and password as "<password>"
And click on login
Then page title should be "Dashboard / nopCommerce administration"
When user click on logout
Then page title should be "nopCommerce demo store. Login"
And close browser

Examples:
| email | password |
| admin@yourstore.com | admin |
| admin@yoursore.com | passwor |


