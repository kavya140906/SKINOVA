# SKINOVA – Smart Skincare Shopping Assistant

## About the Project
SKINOVA is a Java-based Smart Skincare Shopping Assistant that helps users select suitable skincare products based on their skin type, skin concerns and budget.

It provides personalized product recommendations, customized skincare routines and shopping management features through a simple console-based application.

## Features

- **User Authentication:** User registration and login.
- **Product Recommendations:** Recommendations based on skin type, concerns and budget.
- **Skincare Routine Builder:** Personalized face care and lip care routines.
- **Product Catalogue:** Browse and select skincare products.
- **Shopping Cart:** Add, view and manage cart items.
- **Undo Operation:** Undo the last cart action.
- **Usage Duration Estimation:** Estimate product usage duration.
- **Bill Generation:** Calculate the total shopping amount.
- **Order Processing:** Process cart items using FIFO order.

## Technologies Used

- Java
- MySQL
- JDBC
- CSV Dataset

## Data Structures and Algorithms

- ArrayList
- HashMap
- Stack
- Queue
- TreeSet
- Bubble Sort

## Project Structure

| File | Description |
|---|---|
| Main.java | Main application and menu |
| Product.java | Product data model |
| ProductCatalogue.java | Product loading and recommendation logic |
| Cart.java | Shopping cart and billing operations |
| user.java | User authentication |
| jdbc.java | Database connectivity |
| Dataset.csv | Skincare product dataset |

## Database

MySQL is used for storing user registration and login details.

Database name: `skinova_db`

JDBC is used to establish connectivity between Java and MySQL.

## How to Run

1. Install Java JDK.
2. Install MySQL.
3. Create the `skinova_db` database.
4. Configure your MySQL credentials locally.
5. Add MySQL Connector/J to the project.
6. Compile and run the Java application.

## Project Objective

To simplify skincare shopping by providing personalized product recommendations, customized routines and budget-based product selection using Java, data structures and algorithms.
