# OPD Token Allocation Engine (Backend)

This project implements a backend service for allocating OPD (Out-Patient Department) tokens in a hospital setting.  
It focuses on priority-based allocation, dynamic reallocation, and real-world OPD scenarios such as emergencies, cancellations, and waitlists.

---

## 🚑 Problem Statement

Doctors operate in fixed time slots with a maximum patient capacity.  
Patients can arrive from multiple sources such as walk-ins, online bookings, follow-ups, and emergencies.

The system must:
- Enforce per-slot hard capacity limits
- Prioritize critical patients
- Dynamically reallocate tokens when conditions change
- Handle cancellations and no-shows
- Simulate a real OPD day

---

## 🧠 Key Features

- Priority-based token allocation  
  (EMERGENCY > FOLLOW_UP > ONLINE_BOOKING > WALK_IN)
- Hard slot capacity enforcement
- Waitlist management
- Emergency insertion with automatic reallocation
- Cancellation and no-show handling
- Multi-doctor OPD day simulation
- REST API based backend service

---

## 🏗️ Tech Stack

- Java 17  
- Spring Boot  
- Maven  
- REST APIs  
- In-memory data structures  
- Tested using Postman  

---

## 📂 Project Structure
src/main/java/com/medoc/opd
├── controller # REST API endpoints
├── model # Core domain models
├── service # Token allocation logic
├── simulation # OPD day simulation
└── OpdApplication # Application entry point


1. POST /token

Request Body (JSON):
json
{
  "patientId": "P1",
  "source": "WALK_IN"
}

2️.Check Slot Status
GET /token/status

Active: 3, Waitlist: 1

3.Cancel Token / No-Show
DELETE /token/{tokenId}
Token cancelled successfully
Cancelling a token automatically promotes the highest-priority patient from the waitlist.



****Testing****

REST APIs were tested using Postman
Token IDs are logged in the console for cancellation testing
OPD day simulation runs automatically on application startup


****How to Run****

Clone the repository
Open the project in IntelliJ IDEA
Run OpdApplication
Application starts on:


****OPD Day Simulation****

On startup, the application simulates:
One OPD day with multiple doctors
Token allocation per doctor slot
Emergency patient arrivals
Automatic reallocation and waitlist promotion
Console output demonstrates the system behavior clearly.


****Design Decisions & Trade-offs****

In-memory storage is used to focus on correctness of allocation logic
This avoids unnecessary complexity for an assignment-level task
Business logic is cleanly separated from storage
In a production system, the same logic can be backed by:
Relational databases (PostgreSQL / MySQL)
Redis for high-concurrency scenarios
Transactional locking for consistency


****Future Enhancements****

Persistent storage using a database
Multiple time slots per doctor
Authentication and authorization
Metrics and monitoring
Cloud deployment


****Conclusion****

This project demonstrates practical backend engineering skills:
Algorithmic reasoning
Handling real-world edge cases
Clean service-layer design
API-driven development
The solution is extensible, testable, and aligned with real healthcare workflows.




