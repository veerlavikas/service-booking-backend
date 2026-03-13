# Cloud-Native Service Booking Platform - Backend

A robust, distributed backend application for a home service booking platform (handling services like AC repair, electrical, and plumbing). Built to manage concurrent service requests, user authentication, and secure payment processing.

## 🚀 Tech Stack
* **Java 17**
* **Spring Boot** (REST APIs, Data JPA, Security)
* **MySQL** (Relational Database Management)
* **JWT (JSON Web Tokens)** (Stateless User Authentication)
* **Razorpay API** (Payment Gateway Integration)

## ✨ Key Features
* **Secure Authentication:** Implemented JWT-based authentication for secure user registration and login.
* **Payment Processing:** Integrated Razorpay for seamless and secure checkout flows.
* **Distributed Architecture:** Designed to handle concurrent booking requests efficiently.
* **Environment Configuration:** Secure handling of API keys and database credentials using environment variables.

## 🛠️ Prerequisites
To run this project locally, you will need:
* Java 17 or higher
* Maven
* MySQL Server running locally
* A Razorpay Test Account

## ⚙️ Local Setup & Configuration

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/yourusername/your-repo-name.git](https://github.com/yourusername/your-repo-name.git)
   ```

2. **Database Setup:**
   Create a MySQL database named `service_booking`:
   ```sql
   CREATE DATABASE service_booking;
   ```

3. **Environment Variables:**
   This application uses environment variables for security. You must configure the following variables in your IDE or system environment before running the application:
   * `DB_PASSWORD` = Your MySQL root password
   * `JWT_SECRET` = A strong, unique secret key for token generation
   * `RAZORPAY_KEY_ID` = Your Razorpay Key ID
   * `RAZORPAY_KEY_SECRET` = Your Razorpay Key Secret

4. **Run the Application:**
   Navigate to the project directory and run:
   ```bash
   ./mvnw spring-boot:run
   ```
   The server will start on `http://localhost:8080`.
