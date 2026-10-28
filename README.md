E-Commerce Backend Application

A RESTful backend application developed using Java and Spring Boot to manage products, users, categories, and orders.

Tech Stack
Java 17
Spring Boot
Spring Data JPA
Hibernate
MySQL
Maven
REST APIs
Postman
Features
Product management with CRUD operations
User management
Category management
Order management
RESTful API development
Database integration using Spring Data JPA and MySQL
API testing using Postman
Project Structure
src/
├── main/
│   ├── java/
│   │   └── com/ecommerce/e_commerce_spring/
│   │       ├── controller/
│   │       ├── Entity/
│   │       ├── repository/
│   │       └── service/
│   └── resources/
└── test/
How to Run the Project
Clone the repository.
Open the project in IntelliJ IDEA.
Configure your MySQL database connection.
Run ECommerceSpringApplication.java.
API Testing

Use Postman to test the REST API endpoints.

Base URL: http://localhost:8080

Products
Method	Endpoint	Description
GET	/api/products	Get all products
GET	/api/products/{id}	Get a product by ID
POST	/api/products	Create a product
PUT	/api/products	Update a product
DELETE	/api/products/{id}	Delete a product
POST	/api/products/bulk	Create multiple products
Orders
Method	Endpoint	Description
GET	/api/orders	Get all orders
GET	/api/orders/{id}	Get an order by ID
POST	/api/orders	Create an order
PUT	/api/orders	Update an order
DELETE	/api/orders/{id}	Delete an order

Check the corresponding controller classes for the exact supported endpoints and request formats.

Future Improvements
Implement authentication and authorization.
Add request validation and exception handling.
Implement pagination and sorting.
Add Swagger/OpenAPI documentation.
Author

Bala

Full Stack Developer | Java | Spring Boot | React.js | MySQL
