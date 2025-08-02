# 🚗 Parking Management System - Evmak

This is a Spring Boot backend application for managing parking facilities, parking spots, vehicles, parking sessions, payments, violations, and dynamic pricing rules.

It was developed as part of the Evmak Tanzania Software Engineer technical assessment.

---

## 📦 Technologies Used
- Java 17
- Spring Boot 3
- Spring Data JPA (Hibernate)
- MySQL
- Maven
- Lombok
- Postman (for API testing)

---

## ⚙️ Setup Instructions

1️⃣ Clone the Repository
If you are running from a repository:

git clone <your-repository-url>
cd parking-management
Or unzip the provided project files into your local machine.

2️⃣ Configure MySQL Database

1.Open MySQL Workbench or your SQL client.

2.Create the database:

      "CREATE DATABASE parking_management;"


3.Open src/main/resources/application.properties in IntelliJ and update:


      "spring.datasource.url=jdbc:mysql://localhost:3306/parking_management?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
"

3️⃣ Import SQL Schema & Sample Data

1.Open MySQL Workbench.

2.Select your parking_management database.

3.Open the provided SQL file:

"reset_and_insert_sample_data_parking_management.sql
"

4.Execute it .
This will:

⦁	Clear any old data.

⦁	Insert sample users, vehicles, facilities, spots, sessions, payments, violations, and pricing rules.


4️⃣ Run the Application

In IntelliJ IDEA:

1.Right-click your main class (the one with @SpringBootApplication).

2.Select Run.

The app will start on:


http://localhost:8080


📌 API Endpoints

⦁	Users
GET /users → List all users

GET /users/{id} → Get user by ID

POST /users → Create user

PUT /users/{id} → Update user

DELETE /users/{id} → Delete user

⦁	Vehicles
GET /vehicles

GET /vehicles/{id}

POST /vehicles

PUT /vehicles/{id}

DELETE /vehicles/{id}

⦁	Facilities
GET /facilities

GET /facilities/{id}

POST /facilities

PUT /facilities/{id}

DELETE /facilities/{id}

⦁	Spots
GET /spots

GET /spots/{id}

POST /spots

PUT /spots/{id}

DELETE /spots/{id}

⦁	Sessions
GET /sessions

GET /sessions/{id}

POST /sessions

PUT /sessions/{id}

DELETE /sessions/{id}

⦁	Payments
GET /payments

GET /payments/{id}

POST /payments

PUT /payments/{id}

DELETE /payments/{id}

⦁	Violations
GET /violations

GET /violations/{id}

POST /violations

PUT /violations/{id}

DELETE /violations/{id}

⦁	Pricing Rules
GET /pricing-rules

GET /pricing-rules/{id}

POST /pricing-rules

PUT /pricing-rules/{id}

DELETE /pricing-rules/{id}


🧪 Testing with Postman

We have provided a Postman Collection for quick testing:

"parking-management-evmak.postman_collection.json"

How to Import into Postman:
Open Postman.

- Click Import (top-left).

- Choose the JSON file and import.

- In the collection's variables, set:

  " baseUrl = http://localhost:8080"

- Expand the collection and test each request.

✅ All POST and PUT requests already have example JSON bodies included.

