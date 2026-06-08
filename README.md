# Food Delivery App - Microservices Architecture

A modern Food Delivery Application backend built using **Spring Boot microservices**, **Spring Cloud (Eureka & API Gateway)**, and **PostgreSQL (Supabase)**.

## 🏗️ Architecture & Services

The application follows a microservices architecture consisting of the following services:

| Service Name | Port | Description |
| :--- | :--- | :--- |
| **API Gateway** | `8080` | Single entry point for all API calls. Routes requests to specific microservices. |
| **Eureka Server** | `8761` | Service Registry for service discovery. All microservices register themselves here. |
| **User Service** | `8081` | Handles user authentication, registration, and user profiles. |
| **Restaurant Service** | `8082` | Manages restaurants and their menu items. |
| **Order Service** | `8083` | Handles order placements, tracking, and order history. |
| **Payment Service** | `8084` | Manages payment processing and refund logic. |

## 🛠️ Technology Stack

- **Framework**: Spring Boot
- **Language**: Java
- **Build Tool**: Maven
- **Service Discovery**: Spring Cloud Netflix Eureka
- **API Gateway**: Spring Cloud Gateway
- **Database**: PostgreSQL (hosted on Supabase)
- **Communication**: Spring Cloud OpenFeign

## 🚀 API Endpoints

### 1. User Service (`/api/users`)
- `POST /api/users/register` - Register a new user
- `POST /api/users/login` - User login
- `GET /api/users/{id}` - Get user details by ID
- `GET /api/users/all` - Get all users
- `DELETE /api/users/{id}` - Delete a user

### 2. Restaurant Service (`/api/restaurants`)
- `POST /api/restaurants` - Add a new restaurant
- `GET /api/restaurants` - Get all restaurants
- `GET /api/restaurants/{id}` - Get a restaurant by ID
- `DELETE /api/restaurants/{id}` - Delete a restaurant
- `POST /api/restaurants/menu` - Add a new menu item
- `GET /api/restaurants/{id}/menu` - Get menu items for a restaurant
- `GET /api/restaurants/menu/{id}` - Get a specific menu item
- `DELETE /api/restaurants/menu/{id}` - Delete a menu item

### 3. Order Service (`/api/orders`)
- `POST /api/orders` - Place a new order
- `GET /api/orders/{id}` - Get order details by ID
- `GET /api/orders/user/{userId}` - Get all orders for a specific user
- `PUT /api/orders/{id}/status` - Update the status of an order

### 4. Payment Service (`/api/payments`)
- `POST /api/payments` - Process a new payment
- `GET /api/payments/{id}` - Get payment details by ID
- `GET /api/payments/user/{userId}` - Get all payments for a user
- `PUT /api/payments/{id}/refund` - Process a refund for a payment

## 🏃‍♂️ How to Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com/akhilkumar-dot/food-delivery-app.git
   ```

2. **Database Configuration:**
   The project uses PostgreSQL via Supabase. The configuration is already present in the `application.properties` of the individual services. 

3. **Start the microservices:**
   Ensure you start the services in the following order:
   - Run `eureka-server` first
   - Run `api-gateway` next
   - Run the other business services (`user-service`, `restaurant-service`, `order-service`, `payment-service`)

   You can run each service using the Maven wrapper:
   ```bash
   cd <service-folder>
   mvn spring-boot:run
   ```

## 🤝 Contributing
Contributions, issues, and feature requests are welcome!
