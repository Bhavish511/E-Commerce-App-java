# SpringEcom - Spring Boot E-commerce Backend

SpringEcom is a robust RESTful API built using **Spring Boot 3.4.x** and **Java 21**. It serves as a backend for e-commerce applications, managing product listings, categories, stock, and image processing with a PostgreSQL database.

## 🚀 Features

- **Product Management**: Full CRUD (Create, Read, Update, Delete) operations for products.
- **Image Handling**: Upload, store (as BLOB in DB), and retrieve product images.
- **Advanced Search**: Search products by name, description, or category using specific keywords.
- **Filtering**: Fetch products based on multiple criteria.
- **Responsive API**: Built with `@RestController` and `@CrossOrigin` for easy integration with frontend frameworks like React or Angular.

## 🛠️ Tech Stack

- **Framework**: Spring Boot 3.4
- **Language**: Java 21
- **Database**: PostgreSQL
- **ORM**: Spring Data JPA / Hibernate
- **Build Tool**: Maven
- **Utilities**: Lombok (for boilerplate-free code)
- **JSON Handling**: Jackson (with custom date formatting)

## 📋 API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/products` | Get all products |
| `GET` | `/api/product/{id}` | Get a specific product by ID |
| `POST` | `/api/product` | Add a new product (with image) |
| `PUT` | `/api/product/update/{id}` | Update an existing product |
| `DELETE` | `/api/product/{id}` | Delete a product |
| `GET` | `/api/product/{id}/image` | Get the product's image |
| `GET` | `/api/product/search?keyword=...` | Search products by keyword |

## ⚙️ Setup and Installation

### Prerequisites
- **JDK 21** or higher
- **Maven 3.x**
- **PostgreSQL** installed and running

### 1. Database Configuration
Create a database named `Ecom` in PostgreSQL and update `src/main/resources/application.properties` if necessary:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/Ecom
spring.datasource.username=postgres
spring.datasource.password=root
```

### 2. Build and Run
Clone the repository and run the following command in the project root:
```bash
mvn clean install
mvn spring-boot:run
```

The server will start at `http://localhost:8080`.

## 📂 Project Structure
```text
src/main/java/com/bhavish/SpringEcom
├── controller  # REST Endpoints
├── model       # JPA Entities (Product)
├── repo        # Spring Data JPA Repositories
└── service     # Business Logic
```

## 🔮 Future Enhancements
- [ ] Integration with JWT for Secure Authentication.
- [ ] Shopping Cart and Order Management.
- [ ] Payment Gateway Integration (Stripe/Razorpay).
- [ ] Frontend integration with React/Next.js.

---
*Developed by [Bhavish](https://github.com/Bhavish511)*
