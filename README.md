# E-Commerce Backend

A RESTful E-Commerce Backend application developed using **Spring Boot, Spring Data JPA, and MySQL**. The application provides product management functionality, integrates with the Fake Store API, and supports searching, filtering, pagination, input validation, and custom exception handling.

## Features

- **Fake Store API Integration:** Import product data from the Fake Store API into the local MySQL database.
- **Product CRUD Operations:** Create, retrieve, update, and delete products.
- **Product Search:** Search products by exact or partial product name.
- **Category Filtering:** Retrieve products based on category.
- **Price Filtering:** Filter products by minimum and maximum price.
- **Pagination:** Retrieve products in pages using Spring Data JPA.
- **Input Validation:** Validate product fields using Jakarta Bean Validation.
- **Global Exception Handling:** Handle errors using a centralized `GlobalExceptionHandler`.
- **Product Rating:** Store product rating information using an embedded entity.

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Web MVC
- Hibernate
- MySQL
- Maven
- Fake Store API
- Jakarta Bean Validation

## Project Structure

```text
src/main/java/com/hcl/spring_demo/
├── controller/
│   └── ProductController.java
├── exception/
│   ├── InvalidPaginationException.java
│   └── ProductNotFoundException.java
├── handler/
│   ├── ApiErrorResponse.java
│   └── GlobalExceptionHandler.java
├── model/
│   ├── Product.java
│   └── Rating.java
├── repository/
│   └── ProductRepository.java
├── service/
│   └── FakeStoreService.java
└── SpringDemoApplication.java
```

## Database Configuration

1. Install and start MySQL.
2. Create a database named `items`.
3. Configure the database connection in `src/main/resources/application.properties`.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/items
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Set the `DB_PASSWORD` environment variable to your local MySQL password before starting the application. Do not commit database credentials.

## Running the Application

Clone the repository:

```bash
git clone https://github.com/likhitavajinepalli6/e-commerce-backend.git
```

Navigate to the project directory:

```bash
cd e-commerce-backend
```

Build the project:

```bash
mvn clean install
```

Run the application:

```bash
mvn spring-boot:run
```

The application runs at:

`http://localhost:8080`

## API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/products/import/fakestore` | Import products from Fake Store API |
| POST | `/products` | Create a product |
| GET | `/products` | Retrieve all products |
| GET | `/products/{id}` | Retrieve a product by ID |
| PUT | `/products/{id}` | Update a product |
| DELETE | `/products/{id}` | Delete a product |
| GET | `/products/search?name=value` | Search by exact product name |
| GET | `/products/search/contains?name=value` | Search by partial product name |
| GET | `/products/category?category=value` | Filter by category |
| GET | `/products/price/greater?price=100` | Find products above a price |
| GET | `/products/price/less?price=100` | Find products below a price |
| GET | `/products/pagination?page=0&size=5` | Retrieve paginated products |

## API Testing

The API endpoints were tested using **ReqBin**. Testing covered product creation, retrieval, updating, deletion, searching, filtering, pagination, validation errors, and exception handling.

## External API

Fake Store API: https://fakestoreapi.com/products

## Author

Developed as a Spring Boot E-Commerce Backend project.
