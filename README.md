# 🚀 RideShare Backend — Spring Boot + MongoDB + JWT

A mini ride-sharing backend built using **Spring Boot**, **MongoDB**, **JWT Authentication**, **Validation**, and **Clean Architecture**.

This project was created as part of the classroom assignment:
✔ Users register & login
✔ Passengers request rides
✔ Drivers view & accept rides
✔ Both can complete rides

---

## 📂 Project Structure

```
src/main/java/com/mayank/demo
│
├── config/           # Security + JWT Filter
├── controller/       # REST Controllers
├── dto/              # Request/Response DTOs
├── exception/        # Custom Exceptions
├── model/            # MongoDB Entities
├── repository/       # Mongo Repositories
├── service/          # Business Services
└── DemoApplication   # Main Spring Boot App
```

---

# 🧑‍💻 Tech Stack

* **Java 21**
* **Spring Boot 3.2**
* **Spring Security (JWT Auth)**
* **MongoDB**
* **Jakarta Validation**
* **Lombok**
* **Maven**

---

# 🔐 Authentication (JWT)

Every authenticated request must include the token:

```
Authorization: Bearer <your-token>
```

JWT contains:

* `username`
* `role`
* `iat`
* `exp`

---

# 📌 API Overview

| Role        | Endpoint                           | Method | Description             |
| ----------- | ---------------------------------- | ------ | ----------------------- |
| Public      | `/api/auth/register`               | POST   | Register user/driver    |
| Public      | `/api/auth/login`                  | POST   | Get JWT token           |
| USER        | `/api/v1/rides`                    | POST   | Create new ride request |
| USER        | `/api/v1/user/rides`               | GET    | View own rides          |
| DRIVER      | `/api/v1/driver/rides/requests`    | GET    | View all pending rides  |
| DRIVER      | `/api/v1/driver/rides/{id}/accept` | POST   | Accept ride             |
| USER/DRIVER | `/api/v1/rides/{id}/complete`      | POST   | Complete ride           |

---

# 🧪 Testing (Curl Commands)

<details>
<summary>📝 Register Passenger</summary>

```bash
curl -X POST http://localhost:8080/api/auth/register \
 -H "Content-Type: application/json" \
 -d '{"username":"john","password":"1234","role":"ROLE_USER"}'
```

</details>

<details>
<summary>📝 Register Driver</summary>

```bash
curl -X POST http://localhost:8080/api/auth/register \
 -H "Content-Type: application/json" \
 -d '{"username":"driver1","password":"abcd","role":"ROLE_DRIVER"}'
```

</details>

<details>
<summary>🔐 Login (Get JWT Token)</summary>

```bash
curl -X POST http://localhost:8080/api/auth/login \
 -H "Content-Type: application/json" \
 -d '{"username":"john","password":"1234"}'
```

</details>

<details>
<summary>🚕 Passenger Requests Ride</summary>

```bash
curl -X POST http://localhost:8080/api/v1/rides \
 -H "Authorization: Bearer <USER_TOKEN>" \
 -H "Content-Type: application/json" \
 -d '{"pickupLocation":"A","dropLocation":"B"}'
```

</details>

<details>
<summary>🚗 Driver Views Pending Rides</summary>

```bash
curl -X GET http://localhost:8080/api/v1/driver/rides/requests \
 -H "Authorization: Bearer <DRIVER_TOKEN>"
```

</details>

<details>
<summary>🟢 Driver Accepts Ride</summary>

```bash
curl -X POST http://localhost:8080/api/v1/driver/rides/<RIDE_ID>/accept \
 -H "Authorization: Bearer <DRIVER_TOKEN>"
```

</details>

<details>
<summary>📜 User Views Their Rides</summary>

```bash
curl -X GET http://localhost:8080/api/v1/user/rides \
 -H "Authorization: Bearer <USER_TOKEN>"
```

</details>

<details>
<summary>🏁 Complete Ride</summary>

```bash
curl -X POST http://localhost:8080/api/v1/rides/<RIDE_ID>/complete \
 -H "Authorization: Bearer <TOKEN>"
```

</details>

---

# 🧱 Entity Models

### 👤 User

```java
{
  id: String,
  username: String,
  password: String (BCrypt),
  role: ROLE_USER | ROLE_DRIVER
}
```

### 🚕 Ride

```java
{
  id: String,
  userId: String,
  driverId: String?,
  pickupLocation: String,
  dropLocation: String,
  status: REQUESTED | ACCEPTED | COMPLETED,
  createdAt: Date
}
```

---

# ⚙️ Security Flow

1. User logs in → receives JWT
2. Token is included in Authorization header
3. `JwtAuthenticationFilter` validates token
4. Spring Security sets authentication context
5. Controller accesses authenticated user via `claims.getSubject()`

---

# 🧰 Development Notes

### ✔ Passwords stored hashed using BCrypt

### ✔ A random JWT secret key is generated on every startup 

### ✔ Validation on ride creation

### ✔ Global exception handler returns JSON errors

### ✔ MongoDB auto configuration + repositories

---

# 🧾 Example Error Response

```json
{
  "error": "VALIDATION_ERROR",
  "message": "Pickup is required",
  "timestamp": "2025-01-20T12:00:00Z"
}
```

---

# 🚀 Future Enhancements

* Ride cancellation
* Driver availability status
* Pagination for ride history
* Distance + fare calculation
