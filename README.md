# Selenium_saucedemo_project
Selenium Sauce demo Project Handson

Sauce demo : Sample Project Scenario

Scenario 1: Navigation to homepage

Navigate to Sauce demo URL and verify homepage displays
Verify below tabs are visible and clickable in header section

Search - Click on search and verify Search Result title is appear
About Us - Click on About us and verify About Us title is appear
Log In - Click on login and verify Customer login title appear
Sign Up - Click on Sign In and verify Create Account title appear
MyCart - Check Button visibility 
checkout - Check Button visibility 

Verify below tabs are visible and clickable in right side column

Home
Catalog - Click on Catalog and verify list of products appear
Blog
About Us

Verify list of product is on homepage

Scenario 2: Sign Up Account and Log In

Click on sign up from homepage
Verify Create Account title is appear
Click on Create button with null in all fields and verify error message "email and password cant be empty" appears
Enter first name, last name, Email address, password 
Click on Create button
Verify page loads My Account button visible 
Click on My Account and verify Your name is same as you entered.
Click on Log out and verify previous sign up tab display on homepage


Click on login button from homepage and verify customer login title appears
Click on sign in with null and verify error message "Incorrect email or password" appears
Enter email and password and click on Sign In button
Verify My Account page opens with user details same as sign in

Scenario 3: Add product to the cart

From homepage, click on catalog and verify list of product appear with Products Title
Click on any product and get product name from homepage
Verify product name is same and it appear inside product details as well

If Size dropdown is visible , select the size , else click on Add to cart
If colour dropdown is visible, select the colour, else click on Add to cart

Get the value of product 
Click on Add to cart 

Click on MyCart from homepage

Verify product details are same as you selected
Click on Remove and click on My cart again. 
Verify your cart is empty message appear.

Scenario 4: Checkout scenario


If My Cart having product greater than 0,
Click on checkout from homepage
Verify My cart having product same as you added to cart .
Verify price, quantity and total amount.
Change quantity to 2 and verify amount is getting double,
Reset the quantity
Click on checkout from my cart
Get the input values and verify is same as your
Email, First name, Last name
Enter your address, City, state from dropdown, Pin , phone

Fill the section with pay with credit card
Crad number
valid expiration date
CVV

Click on pay now



