Feature: Customers

 Background: Below are the common steps for every scenario
Given Launch the browser
When user navigates to login page using url "https://admin-demo.nopcommerce.com/login"
And user enters email as "admin@yourstore.com" and password as "admin"
And click on login
Then User can view the Dashboard
@sanity
Scenario: Add a new customer 
When user clicks on customer menu
And click on customer menu icon
And click on add new item
Then User can view add new customer page
When user enters cutomer info
And click on save button
Then User can view confirmation message "The new customer has been added successfully."
And close browser
@regression
Scenario: Search customer bu Email
When user clicks on customer menu
And click on customer menu icon
And enter customer email
When click on search button
Then user should find the email in search table
And close browser
@regression
Scenario: Search customer bu NAME
When user clicks on customer menu
And click on customer menu icon
And enter customer Firstname
And enter customer Lastname
When click on search button
Then user should find the Name in search table
And close browser

