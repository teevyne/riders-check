# Race Manager Application

##  Overview
The **Race Manager** application is a Spring Boot project for managing cycling races.  
It provides endpoints to:
1. Get the **Top 3 fastest riders** in a race
2. Get **Riders who did not finish (DNF)** a race
3. Get **Riders who did not participate** in a given race
4. Get **Weather conditions/forecast** for a race location

The app uses **MySQL** for persistence and integrates with the **OpenWeather API** for weather data.

---

##  Setup Instructions

### 1. Prerequisites
- **Java 17+**
- **Maven or Gradle**
- **MySQL 8+**
- **OpenWeather API key** (sign up at [https://openweathermap.org/](https://openweathermap.org/))

### 2. Database Setup
Create a MySQL database:
```sql
CREATE DATABASE race_manager;
```
### 3. Configure application.properties

```xml
spring.application.name=assessment

spring.datasource.url=jdbc:mysql://localhost:3306/race_manager
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect

# Weather API Key
weather.api.key=YOUR_OPENWEATHER_API_KEY
```

### 4. Run the application
```xml
./mvnw spring-boot:run
```

## API Documentation

#### Gt top 3 fastest riders
```xml
GET /api/races/{raceId}/top3
```
#### Response 
```json
[
  {
    "id": 10,
    "timeSeconds": 3600,
    "status": "FINISHED",
    "rider": {
      "id": 1,
      "firstName": "John",
      "lastName": "Doe",
      "club": "Speedsters"
    },
    "race": {
      "id": 5,
      "name": "Tour Lagos 2025"
    }
  }
]
```

#### Get Riders Who Did Not Finish a Race
```xml
GET /api/races/{raceId}/dnf
```
#### Response 
```json
[
  {
    "id": 3,
    "firstName": "Mike",
    "lastName": "Smith",
    "club": "Cyclone Riders"
  },
  {
    "id": 4,
    "firstName": "Emma",
    "lastName": "Brown",
    "club": "Speed Masters"
  }
]

```

#### Get Riders Who Did Not Participate in a Race
```xml
GET /api/races/{raceId}/not-participated

```
#### Response 
```json
[
  {
    "id": 6,
    "firstName": "Chris",
    "lastName": "Evans",
    "club": "Storm Racers"
  }
]
```
