# Flight Management System

A full-stack Flight Management System built using **Spring Boot**, **Spring Data JPA**, **MySQL**, and **React.js**. The application allows users to manage flight records, search flights based on various criteria, and perform CRUD operations through a clean web interface.

## Features

### Flight Management

* Add new flights
* View all flights
* Delete flights

### Search Operations

* Search flight by code
* Search flights by carrier
* Search flights by route (source and destination)
* Search flights within a price range

### REST APIs

* Spring Boot RESTful services
* JSON request and response handling
* Cross-Origin Resource Sharing (CORS) support

### Database Operations

* MySQL database integration
* Spring Data JPA repositories
* Custom JPQL queries

---

## Tech Stack

### Backend

* Java 21
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven

### Frontend

* React.js
* Vite
* HTML5
* CSS3
* JavaScript

### Testing

* JUnit 5
* Mockito
* Spring Boot Test
* MockMvc

---

## Project Structure

Backend

```text
src/main/java
├── controller
├── entity
├── repo
├── service
└── FlightApplication
```

Frontend

```text
flight-app
├── src
│   ├── App.jsx
│   ├── App.css
│   └── main.jsx
└── package.json
```

---

## API Endpoints

| Method | Endpoint                                   | Description                |
| ------ | ------------------------------------------ | -------------------------- |
| POST   | /api/v1/flights                            | Add a new flight           |
| GET    | /api/v1/flights                            | Get all flights            |
| GET    | /api/v1/flights/code/{code}                | Get flight by code         |
| GET    | /api/v1/flights/carrier/{carrier}          | Get flights by carrier     |
| GET    | /api/v1/flights/route?source=&destination= | Get flights by route       |
| GET    | /api/v1/flights/price?min=&max=            | Get flights by price range |
| DELETE | /api/v1/flights/{code}                     | Delete a flight            |

---

## Sample Flight JSON

```json
{
  "code": 101,
  "carrier": "Indigo",
  "source": "Nagpur",
  "destination": "Mumbai",
  "cost": 4500
}
```

---

## Installation and Setup

### Clone Repository

```bash
git clone https://github.com/NirajBhakte/Java-Full-Stack---Flight-Services.git
```

### Backend Setup

1. Configure MySQL database
2. Update application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/flightdb
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

3. Run Spring Boot Application

```bash
mvn spring-boot:run
```

Backend runs on:

```text
http://localhost:9012
```

---

### Frontend Setup

Navigate to frontend directory

```bash
cd flight-app
```

Install dependencies

```bash
npm install
```

Start application

```bash
npm run dev
```

Frontend runs on:

```text
http://localhost:5173
```

---

## Testing

The project includes:

* Repository Testing
* Service Layer Testing
* REST Controller Testing

Tools used:

* JUnit 5
* Mockito
* MockMvc

Run tests:

```bash
mvn test
```

---

## Future Enhancements

* Update flight details
* Authentication and authorization
* Flight booking module
* Pagination and sorting
* Dashboard analytics
* Docker deployment

---

## Author

**Niraj Bhakte**

Java Full Stack Developer | Data Science Student

GitHub:
https://github.com/NirajBhakte
