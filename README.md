# Hotel Management System 🏨

A simple yet robust Hotel Management System initialized as a console application and recently migrated to a **Spring Boot REST API**.

## Features

This application stores data in memory and allows you to manage four primary entities:
- **🏨 Rooms**: View, add, and update room capacities, types, floors, and prices.
- **🧑‍💼 Employees**: View, add, and manage employee profiles including their jobs and salaries.
- **🎒 Guests**: Register hotel guests and manage their profiles.
- **📅 Reservations**: Create reservations linking Guests to Rooms, complete with arrival/departure dates and pricing.

## Getting Started

### Prerequisites
- **Java 17** (or above)
- **Maven** (optional if running directly through your IDE)

### Running the Application Locally

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Adithya-Syam/hotel-management-syatem--spring-boot.git
   cd hotel-management-syatem--spring-boot
   ```
2. **Import into your IDE:** 
   Open the project folder as a Maven project in IntelliJ IDEA, Eclipse, or Visual Studio Code. The IDE will automatically download the dependencies (`spring-boot-starter-web`).
3. **Start the Application:** 
   Run the `main` method in `src/HotelManagementSystem/HotelManagementApplication.java`.
4.  Alternatively, using Maven CLI:
    ```bash
    mvn spring-boot:run
    ```

The web server will start running at `http://localhost:8080`.

## API Endpoints

The system relies on RESTful endpoints to interact with backend data. You can query these endpoints using tools like [Postman](https://www.postman.com/) or by making `curl` requests.

### Employees `/api/employees`
- `GET /api/employees`: Retrieve all employees
- `GET /api/employees/{id}`: Retrieve a specific employee by their ID
- `POST /api/employees`: Add a new employee
- `PUT /api/employees/{id}`: Update an existing employee

### Rooms `/api/rooms`
- `GET /api/rooms`: Retrieve all rooms
- `GET /api/rooms/{id}`: Retrieve a specific room by its ID
- `POST /api/rooms`: Add a new room
- `PUT /api/rooms/{id}`: Update an existing room

### Guests `/api/guests`
- `GET /api/guests`: Retrieve all guests
- `GET /api/guests/{id}`: Retrieve a specific guest by their ID
- `POST /api/guests`: Add a new guest
- `PUT /api/guests/{id}`: Update an existing guest

### Reservations `/api/reservations`
- `GET /api/reservations`: Retrieve all reservations
- `GET /api/reservations/{id}`: Retrieve a specific reservation by their ID
- `POST /api/reservations`: Add a new reservation
- `PUT /api/reservations/{id}`: Update an existing reservation

## Architecture

This project was built using:
- **Java 17**
- **Spring Boot 3.1.x** (Spring Web)
- *In-memory Collections* acting as the database for the current phase.

---

*(Note: The original console application loop can still be found in `Main.java`.)*
