# Food App - Microservices (Spring Boot)

This project contains two independent Spring Boot applications:

- **menu-service** (port `8081`): owns menu items and prices.
- **order-service** (port `8082`): creates orders and calls menu-service through REST/HTTP.

Each service has its own `pom.xml`, application class, and `application.properties` file. They can be built, run, and deployed independently.

## Requirements

- JDK 17 or newer
- Maven 3.6.3 or newer, or an IDE with Maven support

## Run in IntelliJ IDEA / Eclipse / VS Code

1. Open/import the `menu-service` folder as a Maven project.
2. Run `com.example.food.menu.MenuApplication`.
3. Open/import the `order-service` folder as a second Maven project.
4. Run `com.example.food.order.OrderApplication`.

Keep both applications running. Menu service must be available before creating orders.

## Run from PowerShell (with Maven installed)

Open two separate terminals.

Terminal 1:

```powershell
cd path\to\food-microservices\menu-service
mvn spring-boot:run
```

Terminal 2:

```powershell
cd path\to\food-microservices\order-service
mvn spring-boot:run
```

## Test the APIs

### 1. Get the price of pizza

```http
GET http://localhost:8081/menu/price?item=pizza
```

Expected response:

```text
120.0
```

### 2. Check whether an item exists

```http
GET http://localhost:8081/menu/exists?item=burger
```

Expected response:

```text
true
```

### 3. Create an order

```http
POST http://localhost:8082/orders?customer=Mariam&item=pizza
```

Expected response:

```text
Order for pizza costs 120.0 EGP
```

Try an item that is not on the menu:

```http
POST http://localhost:8082/orders?customer=Mariam&item=sushi
```

Expected response:

```text
Error: not on the menu
```

### 4. List orders stored in memory

```http
GET http://localhost:8082/orders
```

The in-memory order list is reset when the order-service application restarts.

## Architecture

```text
Client / Postman
       |
       | POST /orders
       v
  Order Service :8082
       |
       | REST API calls (HTTP GET)
       v
   Menu Service :8081
       |
       v
   Menu prices
```

## Notes

- This is a minimal educational example. Data is stored in memory, not in a database.
- If menu-service is stopped, order-service cannot validate items or retrieve prices.
- The services are separate Spring Boot applications, not merely separate packages in one application.
