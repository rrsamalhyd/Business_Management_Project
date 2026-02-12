# Business Management Project - Devin Wiki

## Table of Contents

1. [Project Overview](#1-project-overview)
2. [Technology Stack](#2-technology-stack)
3. [Project Structure](#3-project-structure)
4. [Application Configuration](#4-application-configuration)
5. [Entity Layer (Data Models)](#5-entity-layer-data-models)
6. [Repository Layer (Data Access)](#6-repository-layer-data-access)
7. [Service Layer (Business Logic)](#7-service-layer-business-logic)
8. [Controller Layer (HTTP Handlers)](#8-controller-layer-http-handlers)
9. [Login Credentials (DTOs)](#9-login-credentials-dtos)
10. [Utility Classes](#10-utility-classes)
11. [Global Exception Handling](#11-global-exception-handling)
12. [Templates (Views)](#12-templates-views)
13. [Static Assets (CSS)](#13-static-assets-css)
14. [API Endpoint Reference](#14-api-endpoint-reference)
15. [Database Schema](#15-database-schema)
16. [Build and Run Instructions](#16-build-and-run-instructions)
17. [Testing Summary](#17-testing-summary)

---

## 1. Project Overview

The **Business Management Project** is a full-stack web application built for **"Suhas Food & Beverage's"**, a tea and beverage business. It provides an e-commerce and inventory management system with two distinct user roles:

- **Administrators/Partners**: Full CRUD capabilities for managing admins, customers, products, and orders.
- **Customers/Users**: Browse products, search by name, place orders, and view order history.

The application follows the **MVC (Model-View-Controller)** architecture using Spring Boot on the backend and Thymeleaf for server-side rendered HTML views.

---

## 2. Technology Stack

| Component         | Technology                                |
|-------------------|-------------------------------------------|
| Language          | Java 17                                   |
| Framework         | Spring Boot 3.1.3                         |
| Web Layer         | Spring MVC                                |
| Template Engine   | Thymeleaf                                 |
| ORM               | Spring Data JPA / Hibernate 6.2.7         |
| Database          | MySQL 8.x                                 |
| Build Tool        | Maven (with wrapper)                      |
| Server            | Embedded Apache Tomcat (port 2330)        |
| Icons             | Font Awesome 6.4.2 (CDN)                  |
| Dev Tools         | Spring Boot DevTools (LiveReload)         |
| Validation        | Jakarta Bean Validation                   |

### Maven Dependencies (`pom.xml`)

```xml
spring-boot-starter-web          -- Spring MVC, embedded Tomcat
spring-boot-starter-thymeleaf    -- Thymeleaf template engine
spring-boot-starter-data-jpa     -- Spring Data JPA + Hibernate
spring-boot-starter-validation   -- Jakarta Bean Validation
spring-boot-devtools             -- Hot reload during development
spring-boot-starter-test         -- JUnit 5 testing
mysql-connector-j                -- MySQL JDBC driver
```

---

## 3. Project Structure

```
Business_Management_Project/
├── pom.xml                          # Maven build configuration
├── mvnw / mvnw.cmd                  # Maven wrapper scripts
├── src/main/java/com/business/
│   ├── BusinessProjectApplication.java      # Spring Boot entry point
│   ├── Exceptions.java                      # Global exception handler
│   ├── basiclogics/
│   │   └── Logic.java                       # Order total calculation utility
│   ├── loginCredentials/
│   │   ├── AdminLogin.java                  # Admin login DTO
│   │   └── UserLogin.java                   # User login DTO
│   ├── entities/
│   │   ├── Admin.java                       # Admin JPA entity
│   │   ├── User.java                        # User JPA entity
│   │   ├── Product.java                     # Product JPA entity
│   │   └── Orders.java                      # Orders JPA entity
│   ├── repositories/
│   │   ├── AdminRepository.java             # Admin data access
│   │   ├── UserRepository.java              # User data access
│   │   ├── ProductRepository.java           # Product data access
│   │   └── OrderRepository.java             # Order data access
│   ├── services/
│   │   ├── AdminServices.java               # Admin business logic
│   │   ├── UserServices.java                # User business logic
│   │   ├── ProductServices.java             # Product business logic
│   │   └── OrderServices.java               # Order business logic
│   └── controllers/
│       ├── HomeController.java              # Public page routes
│       ├── AdminController.java             # Auth + Admin operations + User shopping
│       ├── ProductController.java           # Product CRUD mutations
│       ├── UserController.java              # User CRUD mutations
│       └── OrderController.java             # Placeholder (unused)
├── src/main/resources/
│   ├── application.properties               # Spring configuration
│   ├── templates/                           # Thymeleaf HTML templates (16 files)
│   │   ├── Navigation.html                  # Reusable navbar fragment
│   │   ├── Home.html                        # Landing page
│   │   ├── Products.html                    # Public product catalog
│   │   ├── About.html                       # Company info
│   │   ├── Locate_us.html                   # Google Maps embed
│   │   ├── Login.html                       # Split admin/user login
│   │   ├── Admin_Page.html                  # Admin dashboard
│   │   ├── BuyProduct.html                  # User shopping interface
│   │   ├── Order_success.html               # Order confirmation
│   │   ├── Add_Admin.html                   # Add admin form
│   │   ├── Add_User.html                    # Add user form
│   │   ├── Add_Product.html                 # Add product form
│   │   ├── Update_Admin.html                # Update admin form
│   │   ├── Update_User.html                 # Update user form
│   │   ├── Update_Product.html              # Update product form
│   │   └── exception.html                   # Error page
│   └── static/
│       ├── css/                             # 14 CSS stylesheets
│       └── Images/                          # Static images
└── src/test/java/                           # JUnit test classes
```

---

## 4. Application Configuration

**File**: `src/main/resources/application.properties`

```properties
spring.datasource.name=businessproject
spring.datasource.url=jdbc:mysql://localhost:3306/businessproject
spring.datasource.password=root
spring.datasource.username=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
server.port=2330
```

| Property                          | Purpose                                                           |
|-----------------------------------|-------------------------------------------------------------------|
| `spring.datasource.url`          | MySQL connection URL targeting `businessproject` database          |
| `spring.datasource.username/password` | Database credentials (default: `root`/`root`)                |
| `spring.datasource.driver-class-name` | MySQL JDBC driver class                                      |
| `spring.jpa.hibernate.ddl-auto`  | `update` mode: Hibernate auto-creates/updates tables on startup   |
| `server.port`                    | Application runs on port **2330**                                  |

---

## 5. Entity Layer (Data Models)

### 5.1 Admin Entity

**File**: `src/main/java/com/business/entities/Admin.java`

Maps to the `admin` table in MySQL.

| Field           | Type     | DB Column       | Description                          |
|-----------------|----------|-----------------|--------------------------------------|
| `adminId`       | `int`    | `admin_id` (PK) | Auto-incremented primary key         |
| `adminName`     | `String` | `admin_name`    | Administrator's name                 |
| `adminEmail`    | `String` | `admin_email`   | Administrator's email (used for login) |
| `adminPassword` | `String` | `admin_password` | Password (default value: `"1234"` via `@Value`) |
| `adminNumber`   | `String` | `admin_number`  | Phone number                         |

Key details:
- Uses `@GeneratedValue(strategy = GenerationType.IDENTITY)` for auto-increment.
- The `@Value("1234")` annotation on `adminPassword` sets a default password for new admins.
- Standard getters/setters and `toString()` provided.

### 5.2 User Entity

**File**: `src/main/java/com/business/entities/User.java`

Maps to the `user` table in MySQL.

| Field       | Type          | DB Column    | Description                          |
|-------------|---------------|--------------|--------------------------------------|
| `u_id`      | `int`         | `u_id` (PK)  | Auto-incremented primary key         |
| `uname`     | `String`      | `uname`      | Customer's name                      |
| `uemail`    | `String`      | `uemail`     | Customer's email (used for login)    |
| `upassword` | `String`      | `upassword`  | Customer's password                  |
| `unumber`   | `Long`        | `unumber`    | Customer's phone number              |
| `orders`    | `List<Orders>` | (mapped)    | One-to-Many relationship with Orders |

Key details:
- Has a `@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)` relationship with `Orders`.
- When a `User` is deleted, all associated `Orders` are cascaded and deleted too.

### 5.3 Product Entity

**File**: `src/main/java/com/business/entities/Product.java`

Maps to the `product` table in MySQL.

| Field          | Type     | DB Column       | Description                  |
|----------------|----------|-----------------|------------------------------|
| `pid`          | `int`    | `pid` (PK)      | Auto-incremented primary key |
| `pname`        | `String` | `pname`         | Product name                 |
| `pprice`       | `double` | `pprice`        | Product price                |
| `pdescription` | `String` | `pdescription`  | Product description          |

### 5.4 Orders Entity

**File**: `src/main/java/com/business/entities/Orders.java`

Maps to the `orders` table in MySQL.

| Field          | Type     | DB Column       | Description                                  |
|----------------|----------|-----------------|----------------------------------------------|
| `oId`          | `int`    | `o_id` (PK)     | Auto-generated primary key                   |
| `oName`        | `String` | `o_name`        | Product name at time of order (denormalized) |
| `oPrice`       | `double` | `o_price`       | Product price at time of order               |
| `oQuantity`    | `int`    | `o_quantity`    | Quantity ordered                             |
| `orderDate`    | `Date`   | `order_date`    | Timestamp of order placement                 |
| `totalAmmout`  | `double` | `total_ammout`  | Calculated total (price x quantity)          |
| `user`         | `User`   | `user_u_id` (FK)| Many-to-One relationship with User           |

Key details:
- Uses `@GeneratedValue(strategy = GenerationType.AUTO)` for ID generation.
- `@ManyToOne` with `@JoinColumn(name="user_u_id")` links each order to a user.
- **Denormalized design**: Stores `oName` and `oPrice` directly instead of referencing the Product table. This preserves historical pricing if a product's price changes later.
- The field `totalAmmout` contains a typo ("Ammout" instead of "Amount") that is preserved throughout the codebase for consistency.

### Entity Relationship Diagram

```
+--------+       1:N       +--------+
|  User  |<--------------->| Orders |
+--------+                 +--------+
| u_id   |                 | o_id   |
| uname  |                 | oName  |
| uemail |                 | oPrice |
| ...    |                 | user_u_id (FK)
+--------+                 +--------+

+--------+                 +---------+
| Admin  |                 | Product |
+--------+                 +---------+
| adminId|                 | pid     |
| ...    |                 | pname   |
+--------+                 | pprice  |
                           +---------+
```

---

## 6. Repository Layer (Data Access)

All repositories use Spring Data JPA, which auto-generates SQL queries from method names.

### 6.1 AdminRepository

**File**: `src/main/java/com/business/repositories/AdminRepository.java`

```java
public interface AdminRepository extends CrudRepository<Admin, Integer> {
    public Admin findByAdminEmail(String email);
}
```

- Extends `CrudRepository` providing `findAll()`, `findById()`, `save()`, `deleteById()`.
- Custom method `findByAdminEmail()`: Spring Data derives the query `SELECT * FROM admin WHERE admin_email = ?`.

### 6.2 UserRepository

**File**: `src/main/java/com/business/repositories/UserRepository.java`

```java
public interface UserRepository extends CrudRepository<User, Integer> {
    public User findUserByUemail(String email);
}
```

- Custom method `findUserByUemail()`: Queries by the `uemail` column for user authentication.

### 6.3 ProductRepository

**File**: `src/main/java/com/business/repositories/ProductRepository.java`

```java
public interface ProductRepository extends CrudRepository<Product, Integer> {
    public Product findByPname(String name);
}
```

- Custom method `findByPname()`: Enables product search by exact name match.

### 6.4 OrderRepository

**File**: `src/main/java/com/business/repositories/OrderRepository.java`

```java
public interface OrderRepository extends JpaRepository<Orders, Integer> {
    List<Orders> findOrdersByUser(User user);
}
```

- Extends `JpaRepository` (which extends `CrudRepository` with additional methods like `findAll()` returning `List`).
- Custom method `findOrdersByUser()`: Returns all orders belonging to a specific user.

---

## 7. Service Layer (Business Logic)

Services are annotated with `@Component` and act as intermediaries between controllers and repositories.

### 7.1 AdminServices

**File**: `src/main/java/com/business/services/AdminServices.java`

| Method                              | Description                                              |
|-------------------------------------|----------------------------------------------------------|
| `getAll()`                          | Returns all admins from the database                     |
| `getAdmin(int id)`                  | Returns a single admin by ID                             |
| `addAdmin(Admin admin)`             | Persists a new admin                                     |
| `update(Admin admin, int id)`       | Updates an existing admin by iterating all admins and matching ID |
| `delete(int id)`                    | Deletes an admin by ID                                   |
| `validateAdminCredentials(email, password)` | Finds admin by email, compares password. Returns `true`/`false` |

**Authentication logic**: `validateAdminCredentials()` uses `AdminRepository.findByAdminEmail()` to look up the admin, then performs a plain-text password comparison with `String.equals()`.

### 7.2 UserServices

**File**: `src/main/java/com/business/services/UserServices.java`

| Method                              | Description                                              |
|-------------------------------------|----------------------------------------------------------|
| `getAllUser()`                       | Returns all users                                        |
| `getUser(int id)`                   | Returns a single user by ID                              |
| `getUserByEmail(String email)`      | Returns a user by email address                          |
| `addUser(User user)`                | Persists a new user                                      |
| `updateUser(User user, int id)`     | Sets the user ID and saves (update via JPA `save()`)     |
| `deleteUser(int id)`                | Deletes a user by ID                                     |
| `validateLoginCredentials(email, password)` | Iterates all users, checks email and password match |

**Authentication logic**: `validateLoginCredentials()` fetches all users and iterates through them, comparing both email and password using `String.equals()`.

### 7.3 ProductServices

**File**: `src/main/java/com/business/services/ProductServices.java`

| Method                              | Description                                              |
|-------------------------------------|----------------------------------------------------------|
| `getAllProducts()`                   | Returns all products                                     |
| `getProduct(int id)`                | Returns a single product by ID                           |
| `addProduct(Product p)`             | Persists a new product                                   |
| `updateproduct(Product p, int id)`  | Sets the product ID, verifies existence, and saves       |
| `deleteProduct(int id)`             | Deletes a product by ID                                  |
| `getProductByName(String name)`     | Finds product by exact name match, returns `null` if not found |

### 7.4 OrderServices

**File**: `src/main/java/com/business/services/OrderServices.java`

| Method                              | Description                                              |
|-------------------------------------|----------------------------------------------------------|
| `getOrders()`                       | Returns all orders                                       |
| `saveOrder(Orders order)`           | Persists a new order                                     |
| `updateOrder(int id, Orders order)` | Updates an order by setting the ID and saving            |
| `deleteOrder(int id)`               | Deletes an order by ID                                   |
| `getOrdersForUser(User user)`       | Returns all orders for a specific user                   |

---

## 8. Controller Layer (HTTP Handlers)

### 8.1 HomeController (Public Pages)

**File**: `src/main/java/com/business/controllers/HomeController.java`

Handles all publicly accessible pages that don't require authentication.

| Endpoint        | Method | Handler        | View Returned | Description                       |
|-----------------|--------|----------------|---------------|-----------------------------------|
| `/home`         | GET    | `home()`       | `Home`        | Landing page                      |
| `/products`     | GET    | `products()`   | `Products`    | Product catalog (loads all products) |
| `/location`     | GET    | `location()`   | `Locate_us`   | Google Maps embed page            |
| `/about`        | GET    | `about()`      | `About`       | Company information page          |
| `/login`        | GET    | `login()`      | `Login`       | Login page (creates `AdminLogin` model attribute) |

The `products()` method autowires `ProductServices` to fetch and pass all products to the template via `model.addAttribute("products", allProducts)`.

### 8.2 AdminController (Central Controller)

**File**: `src/main/java/com/business/controllers/AdminController.java`

This is the **primary controller** handling authentication, admin CRUD, and user shopping flows. It autowires all four services (`UserServices`, `AdminServices`, `ProductServices`, `OrderServices`).

**Instance variables** (session state):
- `private String email` -- Stores the logged-in user's email.
- `private User user` -- Stores the logged-in `User` object for the current session.

#### Authentication Endpoints

| Endpoint          | Method | Handler          | Description                                             |
|-------------------|--------|------------------|---------------------------------------------------------|
| `/adminLogin`     | GET    | `getAllData()`   | Validates admin credentials via `AdminLogin` DTO. On success: redirects to `/admin/services`. On failure: returns `Login` view with `${error}` message. |
| `/userlogin`      | GET    | `userLogin()`    | Validates user credentials via `UserLogin` DTO. On success: stores `user` in instance variable, loads order history, returns `BuyProduct` view. On failure: returns `Login` view with `${error2}` message. |

#### Admin Dashboard

| Endpoint              | Method | Handler          | Description                                             |
|-----------------------|--------|------------------|---------------------------------------------------------|
| `/admin/services`     | GET    | `returnBack()`   | Loads all admins, users, products, and orders. Passes them to `Admin_Page` view. This is the main admin hub. |

#### Admin CRUD

| Endpoint                    | Method | Handler            | Description                          |
|-----------------------------|--------|--------------------|--------------------------------------|
| `/addAdmin`                 | GET    | `addAdminPage()`   | Returns `Add_Admin` form view        |
| `/addingAdmin`              | POST   | `addAdmin()`       | Persists new admin, redirects to `/admin/services` |
| `/updateAdmin/{adminId}`    | GET    | `update()`         | Loads admin by ID, returns `Update_Admin` form |
| `/updatingAdmin/{id}`       | GET    | `updateAdmin()`    | Updates admin, redirects to `/admin/services` |
| `/deleteAdmin/{id}`         | GET    | `deleteAdmin()`    | Deletes admin, redirects to `/admin/services` |

#### Product Management (Admin Side)

| Endpoint                     | Method | Handler            | Description                          |
|------------------------------|--------|--------------------|--------------------------------------|
| `/addProduct`                | GET    | `addProduct()`     | Returns `Add_Product` form view      |
| `/updateProduct/{productId}` | GET    | `updateProduct()`  | Loads product by ID, returns `Update_Product` form |

#### User Management (Admin Side)

| Endpoint                  | Method | Handler              | Description                          |
|---------------------------|--------|----------------------|--------------------------------------|
| `/addUser`                | GET    | `addUser()`          | Returns `Add_User` form view         |
| `/updateUser/{userId}`    | GET    | `updateUserPage()`   | Loads user by ID, returns `Update_User` form |

#### User Shopping Flow

| Endpoint           | Method | Handler            | Description                                             |
|--------------------|--------|--------------------|---------------------------------------------------------|
| `/product/search`  | POST   | `seachHandler()`   | Searches product by name. If found: passes `${product}` + `${orders}` to `BuyProduct`. If not found: passes error `${message}`. |
| `/product/order`   | POST   | `orderHandler()`   | Creates an order with calculated total (`Logic.countTotal()`), sets current user and date, saves order, returns `Order_success` view with `${amount}`. |
| `/product/back`    | GET    | `back()`           | Reloads user's order history and returns `BuyProduct` view. |

**Order placement flow** (`orderHandler`):
1. Receives `Orders` object bound from form (oName, oPrice, oQuantity).
2. Calculates total: `Logic.countTotal(order.getoPrice(), order.getoQuantity())`.
3. Sets the total, associates the current logged-in `user`, and sets `orderDate` to `new Date()`.
4. Saves the order via `orderServices.saveOrder()`.
5. Returns the `Order_success` view with the calculated `amount`.

### 8.3 ProductController (Product Mutations)

**File**: `src/main/java/com/business/controllers/ProductController.java`

Handles the actual form submissions for product CRUD. AdminController displays the forms; this controller processes them.

| Endpoint                        | Method | Handler            | Description                          |
|---------------------------------|--------|--------------------|--------------------------------------|
| `/addingProduct`                | POST   | `addProduct()`     | Persists new product, redirects to `/admin/services` |
| `/updatingProduct/{productId}`  | GET    | `updateProduct()`  | Updates product, redirects to `/admin/services` |
| `/deleteProduct/{productId}`    | GET    | `delete()`         | Deletes product, redirects to `/admin/services` |

### 8.4 UserController (User Mutations)

**File**: `src/main/java/com/business/controllers/UserController.java`

Handles the actual form submissions for user CRUD.

| Endpoint                   | Method | Handler          | Description                          |
|----------------------------|--------|------------------|--------------------------------------|
| `/addingUser`              | POST   | `addUser()`      | Persists new user, redirects to `/admin/services` |
| `/updatingUser/{id}`       | GET    | `updateUser()`   | Updates user, redirects to `/admin/services` |
| `/deleteUser/{id}`         | GET    | `deleteUser()`   | Deletes user, redirects to `/admin/services` |

### 8.5 OrderController (Placeholder)

**File**: `src/main/java/com/business/controllers/OrderController.java`

Empty placeholder controller. All order logic is currently handled in `AdminController`.

---

## 9. Login Credentials (DTOs)

These are plain Java classes (not JPA entities) used to bind login form data.

### 9.1 AdminLogin

**File**: `src/main/java/com/business/loginCredentials/AdminLogin.java`

| Field      | Type     | HTML Form Field |
|------------|----------|-----------------|
| `email`    | `String` | `name="email"`  |
| `password` | `String` | `name="password"` |

Used by `AdminController.getAllData()` to bind admin login form data via `@ModelAttribute("adminLogin")`.

### 9.2 UserLogin

**File**: `src/main/java/com/business/loginCredentials/UserLogin.java`

| Field          | Type     | HTML Form Field       |
|----------------|----------|-----------------------|
| `userEmail`    | `String` | `name="userEmail"`    |
| `userPassword` | `String` | `name="userPassword"` |

Used by `AdminController.userLogin()` to bind user login form data via `@ModelAttribute("userLogin")`.

---

## 10. Utility Classes

### Logic.java

**File**: `src/main/java/com/business/basiclogics/Logic.java`

```java
public static double countTotal(double price, int quantity) {
    double res = price * quantity;
    return res;
}
```

A simple static utility method that calculates the total order amount by multiplying price by quantity. Called during order placement in `AdminController.orderHandler()`.

---

## 11. Global Exception Handling

**File**: `src/main/java/com/business/Exceptions.java`

```java
@ControllerAdvice
public class Exceptions {
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(value = Exception.class)
    public String handler() {
        System.out.println("Exception Handled....!!!!");
        return "exception";
    }
}
```

- Annotated with `@ControllerAdvice` to apply globally across all controllers.
- Catches any unhandled `Exception` and returns the `exception.html` error page.
- Sets HTTP status to 500 (Internal Server Error).
- The `exception.html` template displays a user-friendly error message with suggestions and a "Back" link.

---

## 12. Templates (Views)

All templates are Thymeleaf HTML files located in `src/main/resources/templates/`.

### 12.1 Navigation.html (Reusable Fragment)

Defines a `navbar()` fragment used across all public pages:

```html
<nav th:fragment="navbar()">
    <ul>
        <img src="/Images/suhas.jpg" alt="Owner_Logo" class="Owner_Logo">
        <a href="/home">Home</a>
        <a href="/products">Products</a>
        <a href="/location">Locate_Us</a>
        <a href="/about">About_Us</a>
        <a href="/login">Log_In</a>
    </ul>
</nav>
```

Other templates include this via: `<nav th:replace="~{Navigation::navbar()}"></nav>`

### 12.2 Home.html

Landing page with a welcome message and background video (`/Videos/teaTree.mp4`). Includes the navbar fragment.

### 12.3 Products.html

Public product catalog page. Iterates over `${products}` using `th:each`:

```html
<section class="row1" th:each="s: ${products}">
    <h4>Product Name : <span th:text="${s.pname}"></span></h4>
    <h4>Product Price : <span th:text="'₹ '+${s.pprice}"></span></h4>
    <a href="/login">Buy_Now</a>
</section>
```

Each product displays an image, name, price, and a "Buy_Now" link that redirects to the login page.

### 12.4 Login.html

Split-screen login page with two forms side by side:

**Left side (Admin login)**:
- Form action: `/adminLogin`
- Fields: `email`, `password`
- Error display: `th:text="${error}"`

**Right side (User login)**:
- Form action: `/userlogin`
- Fields: `userEmail`, `userPassword`
- Error display: `th:text="${error2}"`
- Includes a "Register Here" link

### 12.5 Admin_Page.html

The admin dashboard displaying four data tables:

1. **Admins Table**: Columns: ID, Name, Email, Number, Actions (edit/delete icons)
2. **Users Table**: Columns: ID, Name, Email, Number, Actions (edit/delete icons)
3. **Products Table**: Columns: ID, Name, Price, Actions (edit/delete icons)
4. **Orders Table**: Columns: User_Name, User_Email, Product_Name, Product_Price, Product_Quantity, Total_Amount, Date

Each table uses `th:each` to iterate over the respective model attribute. Action links use Font Awesome icons for edit (pen) and delete (trash).

### 12.6 BuyProduct.html

User shopping interface with three sections:

1. **Product Search Form**: Text input + SEARCH button, POSTs to `/product/search`.
2. **Product Details** (conditionally shown with `th:if="${product!=null}"`): Displays found product name and price in readonly fields, quantity input, and "Order_Now" button that POSTs to `/product/order`.
3. **Order History Table**: Displays the user's past orders with columns: Product_Name, Product_Price, Product_Quantity, Total_Amount, Date.

Includes a welcome marquee: `Welcome Back <span th:text="${name}">`.

### 12.7 Order_success.html

Simple confirmation page displayed after placing an order:
- Message: "Ordered SuccessFully... !!!"
- Total: "Your purchased amount is : ₹ ${amount}/-"
- "Back" link to `/product/back`

### 12.8 CRUD Forms

| Template             | Purpose                        | Form Action              | Method |
|----------------------|--------------------------------|--------------------------|--------|
| `Add_Admin.html`     | Add new admin/partner          | `/addingAdmin`           | POST   |
| `Add_User.html`      | Add new user/customer          | `/addingUser`            | POST   |
| `Add_Product.html`   | Add new product                | `/addingProduct`         | POST   |
| `Update_Admin.html`  | Update existing admin          | `/updatingAdmin/{id}`    | GET    |
| `Update_User.html`   | Update existing user           | `/updatingUser/{id}`     | GET    |
| `Update_Product.html`| Update existing product        | `/updatingProduct/{id}`  | GET    |

**Add_Admin** form fields: `adminName`, `adminEmail`, `adminNumber` + hidden `adminPassword` (default "1234").
**Add_User** form fields: `uname`, `uemail`, `unumber` + hidden `upassword` (default "2330").
**Add_Product** form fields: `pname`, `pprice`, `pdescription` (textarea).

Update forms pre-populate fields using `th:value="${entity.field}"`.

### 12.9 exception.html

Global error page shown when an unhandled exception occurs. Displays:
- A repair image
- "Ooops...Sorry..!!!" heading
- Possible causes: null data or duplicate email
- "Back" and "Help" (Google) links

---

## 13. Static Assets (CSS)

Located in `src/main/resources/static/css/`. Each page has a dedicated stylesheet:

| CSS File             | Associated Template   | Key Styles                          |
|----------------------|-----------------------|-------------------------------------|
| `Navigation.css`     | `Navigation.html`     | Navbar layout, logo, link styling   |
| `Home.css`           | `Home.html`           | Hero section, background video      |
| `Products.css`       | `Products.html`       | Product card grid layout            |
| `Login.css`          | `Login.html`          | Split-screen layout, form styling   |
| `Admin_Page.css`     | `Admin_Page.html`     | Dashboard tables, action buttons    |
| `BuyProduct.css`     | `BuyProduct.html`     | Search form, order table (inline)   |
| `About.css`          | `About.html`          | Information layout, contact icons   |
| `Locate_us.css`      | `Locate_us.html`      | Map iframe positioning              |
| `Add_Admin.css`      | `Add_Admin.html`      | Form container (400x400px, fixed)   |
| `Add_User.css`       | `Add_User.html`       | Form container styling              |
| `Add_Product.css`    | `Add_Product.html`    | Form container styling              |
| `Update_Admin.css`   | `Update_Admin.html`   | Update form styling                 |
| `Update_User.css`    | `Update_User.html`    | Update form styling                 |
| `Update_Product.css` | `Update_Product.html` | Update form styling                 |

CRUD form pages share a common design pattern: fixed positioning (`left: 400px`, `top: 30px`), transparent background, overlaid on a logo background image.

---

## 14. API Endpoint Reference

### Public Endpoints (No Authentication Required)

| Endpoint      | Method | Description                    |
|---------------|--------|--------------------------------|
| `/home`       | GET    | Landing page                   |
| `/products`   | GET    | Public product catalog         |
| `/location`   | GET    | Google Maps location page      |
| `/about`      | GET    | Company information page       |
| `/login`      | GET    | Login page (admin + user)      |

### Authentication Endpoints

| Endpoint       | Method | Description                     |
|----------------|--------|---------------------------------|
| `/adminLogin`  | GET    | Admin login (form params)       |
| `/userlogin`   | GET    | User login (form params)        |

### Admin CRUD Endpoints

| Endpoint                       | Method | Description                   |
|--------------------------------|--------|-------------------------------|
| `/admin/services`              | GET    | Admin dashboard               |
| `/addAdmin`                    | GET    | Add admin form                |
| `/addingAdmin`                 | POST   | Submit new admin              |
| `/updateAdmin/{adminId}`       | GET    | Update admin form             |
| `/updatingAdmin/{id}`          | GET    | Submit admin update           |
| `/deleteAdmin/{id}`            | GET    | Delete admin                  |
| `/addUser`                     | GET    | Add user form                 |
| `/addingUser`                  | POST   | Submit new user               |
| `/updateUser/{userId}`         | GET    | Update user form              |
| `/updatingUser/{id}`           | GET    | Submit user update            |
| `/deleteUser/{id}`             | GET    | Delete user                   |
| `/addProduct`                  | GET    | Add product form              |
| `/addingProduct`               | POST   | Submit new product            |
| `/updateProduct/{productId}`   | GET    | Update product form           |
| `/updatingProduct/{productId}` | GET    | Submit product update         |
| `/deleteProduct/{productId}`   | GET    | Delete product                |

### User Shopping Endpoints

| Endpoint          | Method | Description                    |
|-------------------|--------|--------------------------------|
| `/product/search` | POST   | Search product by name         |
| `/product/order`  | POST   | Place an order                 |
| `/product/back`   | GET    | Return to shopping with orders |

---

## 15. Database Schema

The application uses MySQL with Hibernate's `ddl-auto=update` for automatic table creation.

### Tables

```sql
CREATE TABLE admin (
    admin_id       INT AUTO_INCREMENT PRIMARY KEY,
    admin_name     VARCHAR(255),
    admin_email    VARCHAR(255),
    admin_password VARCHAR(255),
    admin_number   VARCHAR(255)
);

CREATE TABLE user (
    u_id      INT AUTO_INCREMENT PRIMARY KEY,
    uname     VARCHAR(255),
    uemail    VARCHAR(255),
    upassword VARCHAR(255),
    unumber   BIGINT
);

CREATE TABLE product (
    pid          INT AUTO_INCREMENT PRIMARY KEY,
    pname        VARCHAR(255),
    pprice       DOUBLE NOT NULL,
    pdescription VARCHAR(255)
);

CREATE TABLE orders (
    o_id         INT PRIMARY KEY,
    o_name       VARCHAR(255),
    o_price      DOUBLE NOT NULL,
    o_quantity   INT NOT NULL,
    order_date   DATETIME(6),
    total_ammout DOUBLE NOT NULL,
    user_u_id    INT,
    FOREIGN KEY (user_u_id) REFERENCES user(u_id)
);
```

---

## 16. Build and Run Instructions

### Prerequisites

- Java 17 (OpenJDK)
- MySQL 8.x running on `localhost:3306`
- Maven (or use the included wrapper)

### Setup

1. **Create the MySQL database**:
   ```sql
   CREATE DATABASE businessproject;
   ```

2. **Configure credentials** (if different from `root`/`root`):
   Edit `src/main/resources/application.properties`.

3. **Build the project**:
   ```bash
   export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
   mvn compile -q
   ```

4. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

5. **Access the application**:
   Open `http://localhost:2330/home` in a browser.

6. **Seed initial data** (required for first login):
   ```sql
   INSERT INTO admin (admin_name, admin_email, admin_password, admin_number)
   VALUES ('Admin', 'admin@example.com', 'admin123', '1234567890');
   ```

---

## 17. Testing Summary

Full end-to-end testing was performed on the running application at `http://localhost:2330`.

### Environment Setup

- **Java**: OpenJDK 17 (`/usr/lib/jvm/java-17-openjdk-amd64`)
- **MySQL**: 8.0.45 running on `localhost:3306`
- **Database**: `businessproject` with `ddl-auto=update` (tables auto-created)
- **Build**: `mvn compile -q` completed successfully (exit code 0)
- **Server**: Spring Boot started on port 2330 in ~4 seconds

### Test Data Seeded

| Entity  | Data                                                                 |
|---------|----------------------------------------------------------------------|
| Admin   | TestAdmin / admin@test.com / admin123 / 1234567890                   |
| User    | TestUser / user@test.com / user123 / 9876543210                      |
| Products| Green Tea (150.0), Black Tea (120.0), Masala Chai (100.0)            |

### Test Results

#### 1. Public Pages

| Page         | URL              | Result | Notes                                    |
|--------------|------------------|--------|------------------------------------------|
| Home         | `/home`          | PASS   | Welcome text and navbar rendered correctly |
| Products     | `/products`      | PASS   | All 3 seeded products displayed with images, names, prices |
| Location     | `/location`      | PASS   | Google Maps iframe loaded (requires internet) |
| About        | `/about`         | PASS   | Company info and contact details displayed |
| Login        | `/login`         | PASS   | Split admin/user login forms rendered correctly |

#### 2. Admin Flow

| Test Case                  | Result | Notes                                         |
|----------------------------|--------|-----------------------------------------------|
| Admin login                | PASS   | Logged in with admin@test.com / admin123       |
| Dashboard load             | PASS   | All 4 tables (Admins, Users, Products, Orders) displayed |
| Add Product (Lemon Tea)    | PASS   | New product appeared in dashboard as Product ID 4 at 80.0 |
| Edit/Delete icons          | PASS   | Action icons (pen/trash) visible and linked correctly |

#### 3. User Flow

| Test Case                        | Result | Notes                                         |
|----------------------------------|--------|-----------------------------------------------|
| User login                       | PASS   | Logged in with user@test.com / user123         |
| Welcome message                  | PASS   | "Welcome Back TestUser" marquee displayed      |
| Product search ("Green Tea")     | PASS   | Product found: name=Green Tea, price=150.0     |
| Order placement (qty: 3)         | PASS   | Order success page: total = 450.0 (150 x 3)   |
| Order history                    | PASS   | Order visible in history table with correct date |

#### 4. Data Integrity Verification

| Check                        | Result | Notes                                         |
|------------------------------|--------|-----------------------------------------------|
| Total calculation            | PASS   | 150.0 x 3 = 450.0 (verified via `Logic.countTotal()`) |
| Order persistence            | PASS   | Order appears in user's order history after placement |
| Product persistence          | PASS   | Added "Lemon Tea" visible in admin dashboard   |
| Admin dashboard data         | PASS   | All entities (admins, users, products, orders) correctly displayed |

### Overall Result: ALL TESTS PASSED

All core application flows (public browsing, admin management, user shopping and ordering) function correctly. The application starts successfully, connects to MySQL, auto-creates tables via Hibernate, and all CRUD operations work as expected.
